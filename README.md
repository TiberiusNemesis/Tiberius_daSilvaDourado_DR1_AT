# API REST - Gestão Hospitalar

API REST para gerenciar **pacientes, médicos, consultas e internações**, desenvolvida com
Spring Boot e PostgreSQL.

## Tecnologias

- Java 21 / Spring Boot 3.3.5
- Spring Web, Spring Data JPA, Bean Validation, Spring Boot Actuator
- PostgreSQL (produção) / H2 (testes de integração)
- JUnit 5, Mockito, MockMvc
- Maven, Docker e Docker Compose

## Como executar

Sobe a aplicação e o banco PostgreSQL juntos:

```bash
docker compose up --build
```

- API: http://localhost:8080
- Health check: http://localhost:8080/actuator/health

## Testes

```bash
mvn test
```

- **Testes unitários** (`src/test/java/.../service`): usam Mockito para simular os
  repositórios (cadastro, busca por ID, exclusão e cenário de paciente inexistente).
- **Testes de integração** (`src/test/java/.../controller`): usam `@SpringBootTest` +
  `MockMvc` sobre um banco H2 em memória, validando status HTTP, estrutura do JSON e
  persistência dos dados.

## Endpoints

| Método | Rota                         | Descrição                                   |
| ------ | ---------------------------- | ------------------------------------------- |
| POST   | `/pacientes`                 | Cadastrar paciente                          |
| GET    | `/pacientes/{id}`            | Buscar paciente por ID                      |
| GET    | `/pacientes`                 | Listar pacientes                            |
| DELETE | `/pacientes/{id}`            | Remover paciente                            |
| POST   | `/medicos`                   | Cadastrar médico                            |
| GET    | `/medicos`                   | Listar médicos                              |
| GET    | `/medicos/ranking-consultas` | Médicos por nº de consultas (maior → menor) |
| POST   | `/consultas`                 | Cadastrar consulta                          |
| GET    | `/actuator/health`           | Health check da aplicação                   |

## Dados iniciais

Ao iniciar a aplicação, um `CommandLineRunner` insere automaticamente (se as tabelas
estiverem vazias):

- **Médicos:** Dr. Carlos Mendes (Cardiologista), Dra. Ana Ferreira (Ortopedista)
- **Pacientes:** João Silva, Maria Oliveira
