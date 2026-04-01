# API REST de Gerenciamento de Tarefas — Spring Boot Básico

Projeto final do curso **Spring Boot Básico: MVC e APIs REST** no [DestinoDev](https://destinodev.com).

## Sobre o Projeto

API REST completa para gerenciamento de tarefas pessoais, construída com Spring Boot 3, Spring Data JPA e banco H2 em memória.

## Funcionalidades

- ✅ CRUD completo de tarefas
- ✅ Filtros por status (pendente/concluída) e prioridade
- ✅ Validação de dados com Bean Validation
- ✅ Tratamento de erros centralizado
- ✅ Arquitetura em camadas (Controller → Service → Repository)
- ✅ DTOs para entrada e saída de dados
- ✅ Banco H2 em memória com console web
- ✅ Health check com Spring Actuator

## Tecnologias

- **Java 17**
- **Spring Boot 3.2**
- **Spring MVC** — REST API
- **Spring Data JPA** — Persistência de dados
- **H2 Database** — Banco em memória para desenvolvimento
- **Bean Validation** — Validação de campos
- **Spring Actuator** — Monitoramento
- **Maven** — Gerenciamento de dependências

## Endpoints da API

| Método | Rota | Descrição | Status |
|--------|------|-----------|--------|
| GET | /tarefas | Listar (com filtros) | 200 |
| GET | /tarefas/{id} | Buscar por ID | 200/404 |
| POST | /tarefas | Criar tarefa | 201/400 |
| PUT | /tarefas/{id} | Atualizar | 200/400/404 |
| PATCH | /tarefas/{id}/concluir | Concluir | 200/404 |
| DELETE | /tarefas/{id} | Deletar | 204/404 |
| GET | /tarefas/estatisticas | Estatísticas | 200 |
| GET | /actuator/health | Health check | 200 |

## Pré-requisitos

- Java 17 ou superior
- Maven 3.6+

```bash
java -version  # Deve ser 17+
mvn -version   # Deve ser 3.6+
```

## Como Executar

### 1. Clone o repositório

```bash
git clone https://github.com/SEU_USUARIO/spring-boot-basico-mvc-apis-rest.git
cd spring-boot-basico-mvc-apis-rest
```

### 2. Execute a aplicação

```bash
./mvnw spring-boot:run
```

A aplicação inicia na porta **8080**.

### 3. Acesse o Console H2

Abra o navegador: http://localhost:8080/h2-console

- **JDBC URL**: `jdbc:h2:mem:tarefasdb`
- **User Name**: `sa`
- **Password**: (vazio)

## Testando a API

### Listar todas as tarefas

```bash
curl http://localhost:8080/tarefas
```

### Criar nova tarefa

```bash
curl -X POST http://localhost:8080/tarefas \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Estudar Spring Boot",
    "descricao": "Completar o curso no DestinoDev",
    "prioridade": "ALTA"
  }'
```

### Buscar por ID

```bash
curl http://localhost:8080/tarefas/1
```

### Filtrar por status

```bash
# Tarefas pendentes
curl "http://localhost:8080/tarefas?concluida=false"

# Tarefas por prioridade
curl "http://localhost:8080/tarefas?prioridade=ALTA"
```

### Atualizar tarefa

```bash
curl -X PUT http://localhost:8080/tarefas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Estudar Spring Boot Avançado",
    "prioridade": "ALTA"
  }'
```

### Concluir tarefa

```bash
curl -X PATCH http://localhost:8080/tarefas/1/concluir
```

### Deletar tarefa

```bash
curl -X DELETE http://localhost:8080/tarefas/1
```

### Ver estatísticas

```bash
curl http://localhost:8080/tarefas/estatisticas
```

### Health check

```bash
curl http://localhost:8080/actuator/health
```

## Exemplos de Resposta

### Tarefa criada com sucesso (201 Created)

```json
{
  "id": 1,
  "titulo": "Estudar Spring Boot",
  "descricao": "Completar o curso no DestinoDev",
  "prioridade": "ALTA",
  "concluida": false,
  "criadaEm": "24/03/2026 10:30"
}
```

### Estatísticas (200 OK)

```json
{
  "total": 5,
  "concluidas": 1,
  "pendentes": 4
}
```

### Erro de validação (400 Bad Request)

```json
{
  "status": 400,
  "erro": "Dados inválidos",
  "mensagem": "Verifique os campos",
  "timestamp": "2026-03-24T10:30:00",
  "detalhes": [
    "titulo: O título é obrigatório",
    "prioridade: Deve ser ALTA, MEDIA ou BAIXA"
  ]
}
```

### Recurso não encontrado (404 Not Found)

```json
{
  "status": 404,
  "erro": "Não encontrado",
  "mensagem": "Tarefa com ID 999 não foi encontrada",
  "timestamp": "2026-03-24T10:30:00"
}
```

## Estrutura do Projeto

```
src/main/java/com/destinodev/tarefasapi/
├── TarefasApiApplication.java
├── controller/
│   └── TarefaController.java      ← Endpoints REST
├── service/
│   └── TarefaService.java         ← Lógica de negócio
├── repository/
│   └── TarefaRepository.java      ← Acesso ao banco
├── model/
│   └── Tarefa.java                ← Entidade JPA
├── dto/
│   ├── CriarTarefaRequest.java
│   ├── AtualizarTarefaRequest.java
│   ├── TarefaResponse.java
│   └── EstatisticasResponse.java
└── exception/
    ├── TarefaNaoEncontradaException.java
    ├── RegraDeNegocioException.java
    └── GlobalExceptionHandler.java
```

## Evolução do Projeto

Próximos passos para evoluir esta API:

- **Autenticação**: adicionar Spring Security com JWT
- **Banco Relacional**: trocar H2 por PostgreSQL
- **Migrations**: usar Flyway para versionar o banco
- **Testes**: adicionar testes unitários com JUnit 5 e Mockito
- **Docker**: containerizar com Dockerfile e docker-compose
- **CI/CD**: pipeline com GitHub Actions

## Curso no DestinoDev

Este projeto faz parte do curso gratuito **Spring Boot Básico: MVC e APIs REST**.

Acesse em: [destinodev.com](https://destinodev.com)
