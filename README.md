# Projeto Spring Kafka

Este é um projeto de demonstração que integra o Spring Boot com Apache Kafka para envio de mensagens.

## Descrição

O projeto é uma aplicação Spring Boot que demonstra como publicar mensagens em tópicos do Apache Kafka. A aplicação fornece um endpoint REST que aceita uma string de texto e a envia para um tópico Kafka configurado.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Web**
- **Spring Kafka**
- **Lombok**
- **Maven**
- **Apache Kafka**
- **Zookeeper**
- **Docker**
- **Docker Compose**

## Arquitetura

A aplicação consiste em:
- Um **controlador REST** (`PubController`) que expõe um endpoint `/publish/text` para receber strings de texto
- Um **serviço** (`PubService`) que envia as mensagens para o Kafka
- Um template Kafka configurado para publicar mensagens em um tópico padrão

## Configuração

### Pré-requisitos

- Docker
- Docker Compose
- Java 21
- Maven

### Configurações

O projeto está configurado com as seguintes propriedades:

- Porta do servidor: `8081`
- Servidores Kafka: `localhost:9092`
- Tópico padrão: `MY.TEST.TOPIC.1`

## Como Executar

### 1. Subir o ambiente Kafka

A aplicação inclui um arquivo `docker-compose.yml` que sobe os seguintes serviços:
- Zookeeper na porta 2181
- Kafka na porta 9092
- Kafka UI na porta 8080

Execute o comando abaixo para iniciar o ambiente:

```bash
docker-compose up -d
```

### 2. Executar a aplicação Spring Boot

Você pode executar a aplicação de duas formas:

#### Usando Maven:
```bash
./mvnw spring-boot:run
```

#### Ou construindo o JAR e executando:
```bash
./mvnw clean package
java -jar target/spring_kafka-0.0.1-SNAPSHOT.jar
```

## Uso da API

A aplicação fornece um endpoint que aceita uma string de texto e publica no Kafka:

### Endpoint
```
POST /publish/text
```

### Exemplo de uso:
```bash
curl -X POST http://localhost:8081/publish/text \
  -H "Content-Type: application/json" \
  -d '"Minha mensagem de teste"'
```

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/example/kafka/spring_kafka/
│   │       ├── SpringKafkaApplication.java
│   │       ├── controller/
│   │       │   └── PubController.java
│   │       └── service/
│   │           └── PubService.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/example/kafka/spring_kafka/
            └── SpringKafkaApplicationTests.java
```

## Testes

O projeto inclui testes automatizados e testes para Kafka. Execute os testes com:

```bash
./mvnw test
```

## Monitoramento

Com o Kafka UI em execução, você pode acessar a interface em `http://localhost:8080` para monitorar os tópicos e mensagens.

## Licença

Este projeto é um exemplo de uso do Spring Boot com Kafka e está disponível como demonstração.