# 🏫 Class Manager

API REST desenvolvida com Spring Boot para o gerenciamento de alunos. O projeto oferece operações para criar, listar, consultar, atualizar parcialmente e remover alunos, com persistência em MySQL e identificadores únicos. A API também permite localizar um aluno pela matrícula e publica uma documentação interativa dos endpoints.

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
- **Spring Data JPA/Hibernate:** fazem o mapeamento objeto-relacional e a persistência. O banco usado pela configuração ativa é **MySQL 9.6**, executado em contêiner Docker.
- **Jakarta Validation:** valida os campos obrigatórios e o formato do e-mail no cadastro.
- **Lombok:** reduz código repetitivo na entidade de persistência.
- **Springdoc OpenAPI 3.2.1:** gera a especificação OpenAPI e a interface Swagger UI.
- **Spring Boot Actuator:** disponibiliza endpoints operacionais, incluindo o healthcheck da aplicação.
- **Maven Wrapper:** permite compilar e executar o projeto pelo Maven sem instalar o Maven no computador host.
- **Docker Compose:** inicia a API e o banco de dados sem exigir Java, Maven ou MySQL instalados no computador host.

A aplicação separa as responsabilidades em camadas: `StudentController` converte HTTP em chamadas da aplicação; `StudentService` concentra as operações e regras, como impedir matrícula duplicada; `StudentRepository` abstrai a persistência do modelo; e `StudentDAO`, baseado em Spring Data, acessa as entidades JPA no MySQL. DTOs definem os formatos de entrada e saída, enquanto um mapper converte entre o modelo de domínio e a entidade persistida. Um tratamento global transforma erros conhecidos em respostas HTTP.

```text
Cliente HTTP → StudentController → StudentService → StudentRepository → StudentDAO -> MySQL
                                      ↕                                     ↕
                             DTOs e modelo Student                     StudentEntity
```

O `compose.yml` configura a API e o banco de dados como serviços Docker. A imagem da API é construída em duas etapas: Java 21 e Maven Wrapper são usados somente na etapa de compilação, e a imagem final contém apenas o runtime Java necessário para executar a aplicação.

## 📋 Pré-requisitos

- **Docker Engine** com suporte ao comando `docker compose` e o serviço Docker em execução. No Windows e macOS, o Docker Desktop atende a esse requisito.
- **Git**, caso ainda seja necessário clonar o repositório.
- Um navegador ou cliente HTTP, como `curl`, Postman ou Insomnia, para acessar e testar a API.
- Acesso à internet na primeira compilação da imagem, para baixar as imagens base e as dependências Java.

Não é necessário instalar Java/JDK, Maven ou MySQL no computador host. O Compose constrói e executa a API e o banco; o volume Docker mantém os dados do banco entre reinicializações.

## 🚀 Inicialização

Na primeira execução, crie um arquivo `.env` a partir do exemplo. Os valores do exemplo são somente para desenvolvimento local:

**Windows (PowerShell):**

```powershell
Copy-Item .env.example .env
```

**Linux ou macOS:**

```bash
cp .env.example .env
```

O arquivo `.env` permite personalizar as configurações locais:

| Variável | Uso | Padrão de exemplo |
|---|---|---|
| `MYSQL_DATABASE` | Nome do banco de dados | `classmanager` |
| `MYSQL_USER` | Usuário da aplicação no MySQL | `app` |
| `MYSQL_PASSWORD` | Senha desse usuário | `app` |
| `MYSQL_ROOT_PASSWORD` | Senha administrativa do MySQL | `root` |
| `APP_PORT` | Porta da API publicada no computador | `8080` |

Os valores em `.env.example` são somente para desenvolvimento local. Não use essas senhas em ambientes compartilhados ou produção, não compartilhe nem faça commit do arquivo `.env`.

Na raiz do repositório, construa a imagem e inicie os serviços:

```bash
docker compose up --build -d
```

O primeiro comando pode levar mais tempo, pois compila a aplicação e baixa as imagens e dependências. As execuções seguintes reutilizam as camadas já construídas. Verifique o estado dos serviços:

```bash
docker compose ps
```

A API estará disponível em `http://localhost:8080` (ou na porta definida por `APP_PORT` no `.env`). O Compose só inicia a API depois que o healthcheck do MySQL indicar que o banco está pronto. Não é necessário iniciar serviços em terminais separados.

Consulte os logs da API e do banco:

```bash
docker compose logs -f registration-api
docker compose logs -f registration-database
```

Ao terminar, pare os contêineres:

```bash
docker compose down
```

Os dados do MySQL são mantidos no volume `registration_data` entre reinicializações. Para apagar também o banco persistido, use `docker compose down -v`; **essa operação remove os dados do volume**.

### Configuração e publicação

Em produção, forneça credenciais seguras por um gerenciador de secrets e não publique a porta do banco.

Para publicar a imagem em um registry após fazer login, marque e envie a imagem construída:

```bash
docker compose build registration-api
docker tag classmanager-registration-api:latest registry.example.com/seu-namespace/classmanager:1.0.0
docker push registry.example.com/seu-namespace/classmanager:1.0.0
```

Para usuários executarem uma imagem já publicada sem clonar o código nem compilar localmente, distribua um arquivo Compose que use essa imagem no campo `image` em vez de `build`.

### Desenvolvimento local com Maven

O modo Docker é o recomendado para usuários. Para executar a API diretamente do código durante o desenvolvimento, exponha o banco somente na interface local usando o arquivo de override:

```bash
docker compose -f compose.yml -f compose.dev.yml up -d registration-database
```

Em outro terminal, execute a API pelo Maven Wrapper (`.\mvnw.cmd spring-boot:run` no PowerShell ou `./mvnw spring-boot:run` em Linux/macOS). Nesse modo, configure `SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3307/classmanager`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD` com os mesmos valores do `.env`. Esse fluxo de desenvolvimento requer JDK 21 no host; a execução normal pelo Compose não requer.

## 📍 Endpoints

Todas as rotas usam JSON, exceto quando indicado, e têm o prefixo `/students`.

| Método | Rota | Descrição                      | Sucesso |
|---|---|--------------------------------|---|
| `GET` | `/students` | Lista os alunos                | `200 OK` |
| `GET` | `/students/{id}` | Consulta por ID único          | `200 OK` |
| `GET` | `/students/registration/{registrationNumber}` | Consulta por matrícula         | `200 OK` |
| `POST` | `/students` | Cadastra um aluno              | `201 Created` |
| `PATCH` | `/students/{id}` | Atualiza parcialmente um aluno | `200 OK` |
| `DELETE` | `/students/{id}` | Remove um aluno                | `204 No Content` |

Os identificadores `{id}` são UUIDs gerados pelo sistema. No cadastro, `fullName`, `email` e `registrationNumber` são obrigatórios; o e-mail deve ter formato válido. Uma matrícula já cadastrada resulta em `409 Conflict`, campos inválidos no cadastro em `400 Bad Request`, e consultas ou remoções de alunos inexistentes em `404 Not Found`. O e-mail e a matrícula também têm restrição de unicidade na entidade persistida.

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

## 📚 Documentação interativa

Com a aplicação em execução, acesse:

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Especificação OpenAPI:** `http://localhost:8080/v3/api-docs`
- **Healthcheck da aplicação:** `http://localhost:8080/actuator/health`

Se `APP_PORT` tiver sido alterado no arquivo `.env`, use a porta configurada no lugar de `8080`.

## 💡 Futuras atualizações

- Expansão da cobertura de testes para garantir a integridade e segurança das próximas funcionalidades.
- Criação de front-end conectado a aplicação, para criar uma interface acessível e funcional para qualquer usuário