# ===== ETAPA 1: compilar =====
# Imagem com Maven e Java 17 para gerar o .jar
FROM maven:3.9-eclipse-temurin-17 AS build
# Pasta de trabalho dentro do contêiner
WORKDIR /app
# Copia o projeto inteiro para dentro do contêiner
COPY . .
# Gera o .jar pulando os testes (eles já rodam na sua máquina)
RUN mvn -q clean package -DskipTests

# ===== ETAPA 2: executar =====
# Imagem enxuta, só com o Java necessário para rodar
FROM eclipse-temurin:17-jre
# Pasta de trabalho
WORKDIR /app
# Copia apenas o .jar gerado na etapa 1
COPY --from=build /app/target/lavacao-api-0.0.1-SNAPSHOT.jar app.jar
# Informa que a aplicação usa a porta 8080
EXPOSE 8080
# Comando que liga a API quando o contêiner inicia
ENTRYPOINT ["java", "-jar", "app.jar"]
