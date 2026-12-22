# 🏫 Class Manager — CRUD de alunos

API REST para operações básicas de cadastro de alunos, desenvolvida em Java com Spring Boot. A aplicação permite criar, consultar, atualizar e remover aluno (identificados por um ID gerado pelo sistema) através da manipulação de um banco de dados em memória. 

## 💻 Tecnologias e arquitetura

- **Java 21** como linguagem e plataforma.
- **Spring Boot 4.2.0** para configuração e inicialização da aplicação.
- **Spring Web MVC** para expor os endpoints REST.
- **Spring Data JPA** para persistência e acesso a dados.
- **H2** como banco de dados embarcado disponível em runtime. Sem configuração adicional, o Spring Boot utiliza um banco H2 em memória; os dados não devem ser considerados persistentes após o encerramento da aplicação.
- **Springdoc OpenAPI** para disponibilizar a documentação interativa da API.
- **Maven Wrapper** para executar o projeto sem instalar Maven separadamente.
- **Lombok** para reduzir código repetitivo no modelo.

A implementação segue uma arquitetura em camadas:

```text
Cliente HTTP → StudentController → StudentService → StudentRepository → H2
                                      ↕
                             DTOs e modelo Student
```

O controlador trata as requisições HTTP, a camada de serviço executa as operações, o repositório acessa os dados via JPA, e DTOs definem os formatos de entrada e saída. Um tratamento global converte aluno inexistente em resposta HTTP `404 Not Found`.

## Pré-requisitos

- **JDK 21** instalado e disponível no `PATH` (`java -version`).
- Acesso à internet na primeira execução para o Maven Wrapper baixar o Maven e as dependências.
- Um cliente HTTP para testar os endpoints, como `curl`, Postman ou Insomnia.

Não é necessário instalar Maven nem configurar um servidor de banco de dados: o projeto inclui o Maven Wrapper e o H2.

## Executar a aplicação

Na raiz do repositório, inicie a aplicação com o comando adequado ao seu sistema:

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux ou macOS:**

```bash
./mvnw spring-boot:run
```

Ao iniciar com a configuração padrão, a API fica disponível em `http://localhost:8080`. Mantenha o processo em execução enquanto testa as requisições. Para parar, use `Ctrl+C`.

## 📍 Endpoints

Todos os endpoints usam o prefixo `/students` e trabalham com JSON.

| Método | Rota | Descrição | Resposta de sucesso |
|---|---|---|---|
| `GET` | `/students` | Lista os alunos cadastrados | `200 OK` |
| `GET` | `/students/{id}` | Consulta um aluno pelo ID | `200 OK` |
| `POST` | `/students` | Cadastra um aluno | `201 Created` |
| `PATCH` | `/students/{id}` | Atualiza os campos informados | `200 OK` |
| `DELETE` | `/students/{id}` | Remove um aluno | `204 No Content` |

Se o ID não existir, a consulta, atualização ou remoção retorna `404 Not Found`.

### 👤 Formato dos dados

Cada aluno contém nome completo, e-mail e número de matrícula. Por isso, os campos `fullName`, `email` e `registrationNumber` são obrigatórios no cadastro:

```json
{
  "fullName": "Samuel Silva",
  "email": "samuel@exemplo.com",
  "registrationNumber": "A1234"
}
```

A resposta inclui o `id` gerado:

```json
{
  "id": 1,
  "fullName": "Samuel Silva",
  "email": "samuel@exemplo.com",
  "registrationNumber": "A1234"
}
```

### Exemplos com curl

Criação:

```bash
curl -i -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d "{\"fullName\":\"Samuel Silva\",\"email\":\"samuel@example.com\",\"registrationNumber\":\"A1234\"}"
```

Listagem:

```bash
curl http://localhost:8080/students
```

Consulta por ID:

```bash
curl -i http://localhost:8080/students/1
```

Atualização de campos:

```bash
curl -i -X PATCH http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d "{\"fullName\":\"Samuel Pereira da Silva\",\"email\":\"samuel.silva@example.com\",\"registrationNumber\":\"A1234\"}"
```

Remoção:

```bash
curl -i -X DELETE http://localhost:8080/students/1
```

Os exemplos pressupõem que o aluno de ID `1` exista para as operações de consulta, atualização e remoção. O modelo possui anotações de formato para alguns campos, mas o controlador atual não ativa validação automática dos corpos das requisições; não se deve presumir que todas as entradas inválidas serão rejeitadas com uma resposta de validação padronizada.

## Documentação OpenAPI

Com a aplicação em execução, a interface Swagger UI do Springdoc normalmente pode ser acessada em:

```text
http://localhost:8080/swagger-ui/index.html
```

O documento OpenAPI está disponível em:

```text
http://localhost:8080/v3/api-docs
```

## 💡 Futuras atualizações

- Integração com SQL, garantindo a persistência dos alunos com um banco de dados relacional
- Implementação de autenticação, autorização, paginação, busca por matrícula e regras de unicidade de aluno.
- Adição de validação automática dos DTOs.
- Criação de testes com JUnit para garantir a integridade e segurança do projeto.
- Criação de front-end conectado a aplicação, para criar uma interface acessível e funcional para qualquer usuário
