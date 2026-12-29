# 🏫 Class Manager

API REST para cadastro e gerenciamento de alunos. O projeto oferece operações para criar, listar, consultar, atualizar parcialmente e remover alunos, com persistência em MySQL e identificadores UUID. A API também permite localizar um aluno pela matrícula e publica uma documentação interativa dos endpoints.

## Funcionalidades

- Cadastro de alunos com nome completo, e-mail e matrícula.
- Listagem e consulta por id ou número de matrícula.
- Atualização parcial dos dados e remoção de alunos.
- Validação dos dados recebidos no cadastro e prevenção de matrículas duplicadas.
- Respostas HTTP adequadas para sucesso, dados inválidos, registros inexistentes e matrícula já cadastrada.
- Documentação interativa da API via Swagger UI.

## 💻 Tecnologias e arquitetura

- **Java 21:** linguagem e plataforma de execução.
- **Spring Boot 4.2.0:** configura e inicializa a aplicação.
- **Spring Web MVC:** recebe as requisições HTTP e expõe os recursos REST.
- **Spring Boot Docker Compose:** integra a inicialização da aplicação aos serviços definidos no arquivo compose.yml.
- **Spring Data JPA/Hibernate:** fazem o mapeamento objeto-relacional e a persistência. O banco usado pela configuração ativa é **MySQL 9.6**, executado em contêiner Docker.
- **Jakarta Validation:** valida os campos obrigatórios e o formato do e-mail no cadastro.
- **Lombok:** reduz código repetitivo na entidade de persistência.
- **Springdoc OpenAPI:** gera a especificação OpenAPI e a interface Swagger UI.
- **Maven Wrapper:** permite compilar, testar e executar o projeto sem instalar Maven separadamente.

A aplicação separa as responsabilidades em camadas: `StudentController` converte HTTP em chamadas da aplicação; `StudentService` concentra as operações e regras, como impedir matrícula duplicada; `StudentRepository` abstrai a persistência do modelo; e `StudentDAO`, baseado em Spring Data, acessa as entidades JPA no MySQL. DTOs definem os formatos de entrada e saída, enquanto um mapper converte entre o modelo de domínio e a entidade persistida. Um tratamento global transforma erros conhecidos em respostas HTTP.

```text
Cliente HTTP → StudentController → StudentService → StudentRepository → StudentDAO -> MySQL
                                      ↕                                     ↕
                             DTOs e modelo Student                     StudentEntity
```

O `compose.yml` configura somente o banco de dados. **A API não é empacotada em contêiner neste repositório**: ela roda na máquina host pelo Maven Wrapper, enquanto o MySQL roda no Docker.

## Pré-requisitos

- **JDK 21**, disponível no `PATH` (`java -version`).
- **Docker Engine** com suporte ao comando `docker compose` e o serviço Docker em execução. No Windows e macOS, o Docker Desktop atende a esse requisito.
- **Git**, caso ainda seja necessário clonar o repositório.
- Um cliente HTTP, como `curl`, Postman ou Insomnia, para testar a API.
- Acesso à internet na primeira execução, para baixar o Maven e as dependências do projeto.

Não é necessário instalar Maven nem MySQL localmente. O Compose inicia o banco e cria o volume Docker usado para persistir os seus dados.

## Inicialização

Na raiz do repositório, inicie o banco:

```bash
docker compose up -d
```

Confirme que o contêiner está em execução:

```bash
docker compose ps
```

Inicie a API em outro terminal, também na raiz do projeto:

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux ou macOS:**

```bash
./mvnw spring-boot:run
```

O Spring Boot está integrado ao Compose e também consegue iniciar o serviço definido em `compose.yml` durante a inicialização da aplicação, desde que o Docker esteja disponível. O comando explícito `docker compose up -d` permite verificar e iniciar o banco antes de executar a API.

Quando a inicialização terminar, a API estará disponível em `http://localhost:8080`. Mantenha o processo da aplicação ativo enquanto testa as rotas. Para encerrá-lo, use `Ctrl+C`.

Para consultar os logs do banco:

```bash
docker compose logs -f registration-database
```

Ao terminar, pare os contêineres com:

```bash
docker compose down
```

Os dados do MySQL são mantidos no volume `registration_data` entre reinicializações. Para apagar também o banco persistido, use `docker compose down -v`; **essa operação remove os dados do volume**.

## 📍 Endpoints

Todas as rotas usam JSON, exceto quando indicado, e têm o prefixo `/students`.

| Método | Rota | Descrição                      | Sucesso |
|---|---|--------------------------------|---|
| `GET` | `/students` | Lista os alunos                | `200 OK` |
| `GET` | `/students/{id}` | Consulta por ÍD único          | `200 OK` |
| `GET` | `/students/registration/{registrationNumber}` | Consulta por matrícula         | `200 OK` |
| `POST` | `/students` | Cadastra um aluno              | `201 Created` |
| `PATCH` | `/students/{id}` | Atualiza parcialmente um aluno | `200 OK` |
| `DELETE` | `/students/{id}` | Remove um aluno                | `204 No Content` |

Os identificadores `{id}` são UUIDs gerados pelo sistema. No cadastro, `fullName`, `email` e `registrationNumber` são obrigatórios; o e-mail deve ter formato válido. Uma matrícula já cadastrada resulta em `409 Conflict`, campos inválidos no cadastro em `400 Bad Request`, e consultas, alterações ou remoções de alunos inexistentes em `404 Not Found`. O e-mail e a matrícula também têm restrição de unicidade na entidade persistida.

O corpo de cadastro usa este formato:

```json
{
  "fullName": "Samuel Silva",
  "email": "samuelsilva@example.com",
  "registrationNumber": "A1234"
}
```

A resposta de criação contém os mesmos dados e o UUID gerado. A resposta também inclui um cabeçalho `Location` apontando para o recurso criado:

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "fullName": "Samuel Silva",
  "email": "samuelsilva@example.com",
  "registrationNumber": "A1234"
}
```

No `PATCH`, envie somente os campos que deseja alterar. Por exemplo:

```json
{
  "fullName": "Samuel Pereira da Silva"
}
```

### Exemplos com curl

Crie um aluno:

```bash
curl -i -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Samuel Silva","email":"samuelsilva@example.com","registrationNumber":"A1234"}'
```

Copie o `id` retornado para consultar o aluno:

```bash
curl http://localhost:8080/students/550e8400-e29b-41d4-a716-446655440000
```

Liste os alunos:

```bash
curl http://localhost:8080/students
```

Busque pela matrícula:

```bash
curl http://localhost:8080/students/registration/A1234
```

Atualize parcialmente o aluno:

```bash
curl -i -X PATCH http://localhost:8080/students/550e8400-e29b-41d4-a716-446655440000 \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Samuel Pereira da Silva"}'
```

Remova o aluno:

```bash
curl -i -X DELETE http://localhost:8080/students/550e8400-e29b-41d4-a716-446655440000
```

Em PowerShell, use `curl.exe` no lugar de `curl` caso o nome esteja associado ao alias `Invoke-WebRequest`.

## Documentação interativa

Com a aplicação em execução, acesse:

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Especificação OpenAPI:** `http://localhost:8080/v3/api-docs`

## 💡 Futuras atualizações

- Adição do ecossistema Java na inicialização do contêiner
- Criação de testes com JUnit para garantir a integridade e segurança do projeto.
- Criação de front-end conectado a aplicação, para criar uma interface acessível e funcional para qualquer usuário