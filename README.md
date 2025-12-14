# Encurtador de URL

Este projeto é uma API simples de encurtamento de URLs construída com Spring Boot.
Ele permite que você crie URLs curtas que redirecionam para a URL original.
Links expirados são limpos automaticamente do banco de dados.

## Como Instalar e Rodar

1.  **Pré-requisitos**:
    - Java 21
    - Maven
    - Docker

2.  **Clone o repositório**:
    ```bash
    git clone <url-do-repositorio>
    cd urlShortener
    ```

3.  **Inicie o banco de dados com o Docker**:
    Navegue até o diretório `docker` e execute o seguinte comando para iniciar o contêiner do PostgreSQL:
    ```bash
    docker-compose up -d
    ```

4.  **Execute a aplicação**:
    Na raiz do projeto, execute a aplicação usando o Maven:
    ```bash
    mvn spring-boot:run
    ```
    A aplicação estará disponível em `http://localhost:8080`.

## Rotas da API

-   `POST /shorten-url`: Cria uma nova URL curta.
-   `GET /{shortUrl}`: Redireciona para a URL original.
