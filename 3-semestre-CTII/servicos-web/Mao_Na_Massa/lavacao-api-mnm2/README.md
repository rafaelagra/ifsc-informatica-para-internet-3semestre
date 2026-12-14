# Lavação API — Mão na Massa 2

API REST em Spring Boot para gestão de clientes, veículos, marcas, modelos e cores de uma lavação.
Recursos: camadas (controller, service, repository), DTOs com Jakarta Bean Validation, ModelMapper,
Lombok, tratamento global de exceções, documentação Swagger e Spring Security (HTTP Basic).

## Tecnologias
Java 17 · Spring Boot 4.1.1 · Spring Data JPA (Hibernate) · H2 · Lombok · ModelMapper 3.2.0 ·
springdoc-openapi 3.0.0 · Spring Security · Maven (wrapper 3.9.11)

## Usuários
| Usuário | Senha    | Papel | Pode fazer                    |
|---------|----------|-------|-------------------------------|
| admin   | admin123 | ADMIN | GET, POST, PUT, DELETE        |
| user    | user123  | USER  | somente GET                   |

## Como rodar localmente
Pré-requisito: JDK 17 instalado.

**Pelo IntelliJ:** abra a pasta do projeto, aguarde o Maven sincronizar e execute
`LavacaoApiApplication` (botão verde de "play" ao lado do método `main`).

**Pelo terminal**, dentro da pasta do projeto:
```
mvnw spring-boot:run          (Windows)
./mvnw spring-boot:run        (Linux/Mac)
```

Endereços com a aplicação ligada:
- API: http://localhost:8080 (ex.: http://localhost:8080/marcas)
- Swagger: http://localhost:8080/swagger-ui.html (clique em **Authorize** e informe admin / admin123)
- H2 Console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:db_lavacao`, usuário `sa`, senha vazia)

O banco é em memória: os dados são apagados sempre que a aplicação é desligada.
Para recarregar dados de exemplo, execute o conteúdo de `script-banco.sql` no H2 Console
com o banco vazio (apague antes as tabelas com `DROP ALL OBJECTS;`, já que o Hibernate as cria na inicialização).

## Testes
- Unitários: `mvnw test`
- Manuais: importe `lavacao-api-mnm2.postman_collection.json` no Postman e execute as pastas de 1 a 8,
  na ordem, com a aplicação recém-iniciada.

## Gerar o pacote e executar (.jar)
```
mvnw clean package
java -jar target/lavacao-api-0.0.1-SNAPSHOT.jar
```

## Implantação na nuvem (Docker)
O `Dockerfile` da raiz compila e executa a aplicação num contêiner:
```
docker build -t lavacao-api .
docker run -p 8080:8080 lavacao-api
```
Esse mesmo Dockerfile pode ser usado em serviços de nuvem que aceitam contêineres
(Render, Railway, Fly.io, Google Cloud Run etc.): crie um serviço apontando para o repositório
do projeto, escolha implantação via Dockerfile e exponha a porta 8080.
Em produção, troque o H2 em memória por um banco persistente (MySQL/PostgreSQL) e as senhas fixas
por variáveis de ambiente.

## Endpoints
| Recurso  | Endpoints |
|----------|-----------|
| Clientes | POST /clientes · GET /clientes · GET /clientes/{id} · PUT /clientes/{id} · DELETE /clientes/{id} |
| Marcas   | POST /marcas · GET /marcas · GET /marcas/{id} · PUT /marcas/{id} · DELETE /marcas/{id} |
| Modelos  | POST /modelos · GET /modelos · GET /modelos/{id} · PUT /modelos/{id} · DELETE /modelos/{id} |
| Cores    | POST /cores · GET /cores · GET /cores/{id} · PUT /cores/{id} · DELETE /cores/{id} |
| Veículos | POST /veiculos · GET /veiculos · GET /veiculos/{id} · PUT /veiculos/{id} · DELETE /veiculos/{id} |

Códigos de resposta: 200 OK · 201 Created · 204 No Content · 400 dados inválidos ·
401 sem login · 403 sem permissão · 404 não encontrado · 409 regra de negócio violada.
