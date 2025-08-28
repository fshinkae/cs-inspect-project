# CS Inspect - User Service

## Configuração do Ambiente

### Pré-requisitos
- Docker
- Docker Compose
- Java 17
- Maven

### Configuração do Banco de Dados com Docker

1. Na pasta raiz do projeto, execute:
```bash
docker-compose up -d
```

Este comando irá:
- Criar um container MySQL
- Configurar o banco de dados cs_inspect
- Expor a porta 3306
- Configurar as credenciais definidas no docker-compose.yml

### Verificar status do container
```bash
docker ps
```

### Parar o container
```bash
docker-compose down
```

### Logs do container
```bash
docker logs cs_inspect_mysql
```

## Executando a Aplicação

1. Certifique-se que o container MySQL está rodando
2. Execute a aplicação:
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

## Endpoints da API

### Registro de Usuário
```http
POST /api/users/register
Content-Type: application/json

{
    "name": "João Silva",
    "email": "joao@email.com",
    "password": "senha123",
    "steamName": "joaosilva",
    "steamProfile": "https://steamcommunity.com/id/joaosilva"
}
```

### Buscar Usuário por ID
```http
GET /api/users/{id}
```
