# 📧📦 Microservices com Spring Boot, CloudAMQP e PostgreSQL

Este projeto demonstra uma **arquitetura de microsserviços orientada a eventos (Event-Driven Architecture)** utilizando **Spring Boot**, **RabbitMQ gerenciado via CloudAMQP** e **PostgreSQL**.

O fluxo principal consiste no **User Service** publicando mensagens de email em uma fila RabbitMQ, enquanto o **Email Service** consome essas mensagens de forma assíncrona.

---

## 🧩 Arquitetura

```
┌──────────────┐        CloudAMQP        ┌──────────────┐
│  User Service│ ──▶  email-queue  ──▶  │ Email Service│
└──────────────┘                         └──────────────┘
        │                                        │
   PostgreSQL                               PostgreSQL
```

---

## 🚀 Microsserviços

### 🔹 User Service (Producer)
Responsável por:
- Registrar usuários
- Publicar eventos de email no RabbitMQ

**Porta:** `8081`

---

### 🔹 Email Service (Consumer)
Responsável por:
- Consumir mensagens da fila `email-queue`
- (Futuro) Persistir e enviar emails

---

## 🛠 Tecnologias Utilizadas

- Java 21+
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring AMQP
- **CloudAMQP (RabbitMQ gerenciado – AMQPS)**
- PostgreSQL
- Docker & Docker Compose
- Maven

---

## 🐳 Infraestrutura

### PostgreSQL (local via Docker)

Cada microserviço possui seu próprio banco de dados PostgreSQL rodando localmente via Docker.

#### User Service DB
```yaml
services:
  postgres:
    image: postgres:16
    container_name: ms-user-db
    environment:
      POSTGRES_DB: ms-user-ms
      POSTGRES_USER: postgres-user
      POSTGRES_PASSWORD: postgres-password
    ports:
      - "5436:5432"
```

#### Email Service DB
```yaml
services:
  postgres:
    image: postgres:16
    container_name: ms-email-db
    environment:
      POSTGRES_DB: ms-email-ms
      POSTGRES_USER: postgres-email
      POSTGRES_PASSWORD: postgres-password
    ports:
      - "5435:5432"
```

---

## ☁️ RabbitMQ (CloudAMQP)

O projeto utiliza **CloudAMQP**, portanto **não há RabbitMQ local via Docker**.

### Configuração Spring (`application.yml`)
```yaml
spring:
  rabbitmq:
    addresses: amqps://leopard.lmq.cloudamqp.com
    username: yqrolmrn
    password: ********
    virtual-host: yqrolmrn
```

> ⚠️ **Nunca versionar credenciais reais em repositórios públicos.**  
> Utilize variáveis de ambiente ou secrets.

---

## 📬 Fila

- **Nome:** `email-queue`
- **Tipo:** Durable
- Criada automaticamente pelo **Email Service**

---

## 📡 Endpoint do User Service

### Registrar usuário e disparar email
```
POST /users/register
```

### Exemplo via curl
```bash
curl -X POST "http://localhost:8081/users/register?name=Guilherme&email=gui@email.com"
```

---

## 🔁 Fluxo da Aplicação

1. Cliente chama o endpoint `/users/register`
2. User Service registra o usuário
3. User Service publica um evento no RabbitMQ
4. Email Service consome a mensagem da fila
5. A mensagem é processada (log / persistência futura)

---

## 📂 Estrutura de Pastas (simplificada)

```
user-service
 ├─ configuration
 ├─ controller
 ├─ producer
 ├─ service
 └─ dto

email-service
 ├─ configuration
 ├─ consumer
 ├─ domain
 ├─ dto
 ├─ enums
 ├─ repository
 └─ service
```

---

## 🧪 Possíveis Evoluções

- Exchange + Routing Keys
- Persistência completa de emails
- Envio real de email (JavaMailSender)
- Retry + Dead Letter Queue (DLQ)
- Observabilidade (Prometheus + Grafana)
- Resiliência (Circuit Breaker)

---

## 👨‍💻 Autor

**Guilherme Oliveira**  
Backend Developer | Java | Spring Boot | Microsserviços

---

⭐ Se este projeto te ajudou, considere dar uma estrela no GitHub!
