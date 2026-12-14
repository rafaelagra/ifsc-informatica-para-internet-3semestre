<div align="center">

# 🎓 IFSC · Informática para Internet — 3º Semestre

**Repositório acadêmico com as atividades práticas do 3º semestre do Curso Técnico em Informática para Internet do Instituto Federal de Santa Catarina (IFSC).**

![Status](https://img.shields.io/badge/status-concluído-success?style=flat-square)
![Semestre](https://img.shields.io/badge/semestre-3º-blue?style=flat-square)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.1-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![PHP](https://img.shields.io/badge/PHP-777BB4?style=flat-square&logo=php&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)

[Sobre](#-sobre) •
[Disciplinas](#-disciplinas-e-atividades) •
[Estrutura](#-estrutura-do-repositório) •
[Tecnologias](#-tecnologias) •
[Como executar](#-como-executar) •
[Outros semestres](#-outros-semestres)

</div>

---

## 📌 Sobre

Este repositório reúne as atividades avaliativas desenvolvidas ao longo do **3º semestre** do curso, organizadas por disciplina. Os trabalhos cobrem quatro frentes complementares do desenvolvimento para internet:

| Área | O que foi praticado |
|------|---------------------|
| 🌐 **Desenvolvimento Web** | Comunicação assíncrona cliente-servidor com AJAX, PHP e MySQL |
| 🔌 **Serviços Web** | Consumo de APIs públicas e construção de APIs REST com Spring Boot |
| 🧪 **Teste de Software** | Condições e casos de teste com a técnica de partição de equivalência |
| 📊 **Análise de Dados** | Ciência de dados e estatística descritiva com Python e Pandas |

---

## 📚 Disciplinas e Atividades

### 🌐 Desenvolvimento Web III

> 📁 [`desenvolvimento-web-III/`](./desenvolvimento-web-III)

#### Mão na Massa 1 — Relatório de veículos com AJAX

Evolução da aplicação de cadastro de clientes e veículos desenvolvida em *Desenvolvimento Web II*. A atividade adiciona uma listagem de veículos que é carregada de forma **assíncrona**, sem recarregar a página.

**O que foi implementado:**

- Novo link **“Listar dados de veículos”** na página inicial (`home.html`).
- Página `listar_veiculos.html`, que referencia o script externo `manipula-ajax.js`.
- Função JavaScript que cria o objeto AJAX (`XMLHttpRequest`), abre a conexão com o servidor e trata a resposta.
- Script `busca_veiculos.php`, que consulta **todos os veículos** cadastrados no MySQL usando as *includes* de conexão reaproveitadas do semestre anterior.
- Renderização dos dados em uma **tabela HTML** estilizada com CSS (`estilo.css`).

**Fluxo da requisição:**

```text
home.html ──► listar_veiculos.html ──► manipula-ajax.js ──(XMLHttpRequest)──► busca_veiculos.php ──► MySQL
                        ▲                                                            │
                        └────────────────── tabela HTML ◄────── resposta ────────────┘
```

<details>
<summary><b>📄 Arquivos do projeto (dentro do .zip)</b></summary>

| Arquivo | Função |
|---------|--------|
| `home.html` | Página inicial com os links da aplicação |
| `listar_veiculos.html` | Página do relatório, onde a tabela é montada |
| `manipula-ajax.js` | Criação do objeto AJAX e tratamento da resposta |
| `busca_veiculos.php` | Consulta dos veículos no banco de dados |
| `formulario_cliente.html` / `salvar_cliente.php` | Cadastro de clientes |
| `formulario_veiculo.html` / `salvar_veiculo.php` | Cadastro de veículos |
| `*.inc.php` | *Includes* de conexão, criação do banco/tabelas, UTF-8 e desconexão |
| `estilo.css` | Folha de estilos da aplicação e da tabela |

</details>

📸 Captura do resultado: [`listar_veiculos_cadastrados.png`](./desenvolvimento-web-III/Mao_Na_Massa)

---

### 🔌 Serviços Web

> 📁 [`servicos-web/`](./servicos-web)

#### Atividade Complementar — Consumo da API ViaCEP

Introdução aos fundamentos de serviços web com o consumo da API pública [ViaCEP](https://viacep.com.br). Foram feitas **diferentes requisições** seguindo a documentação oficial: consulta por CEP, busca por endereço e respostas em formatos variados. Cada resultado foi documentado com captura de tela e explicação.

📄 Entrega: [`AC SW-ViaCep-CTII.pdf`](./servicos-web/Atividade_Complementar)

---

#### Mão na Massa 1 — API REST para uma lavação de veículos

> 📁 [`servicos-web/Mao_Na_Massa/lavacao-api/`](./servicos-web/Mao_Na_Massa/lavacao-api)

API REST criada com **Spring Boot** e **Jakarta Persistence API (JPA)** para gerenciar os recursos de uma lavação de veículos, com operações **CRUD completas**.

- Projeto **Maven** com banco **H2 em memória** configurado no `application.properties`.
- **Entidades JPA:** `Cliente`, `Marca`, `Modelo`, `Motor`, `Cor` e `Veiculo`, além dos enums `ECategoria` e `ETipoCombustivel`.
- **Repositórios** que estendem `JpaRepository`.
- **Controllers** com os endpoints CRUD de cada recurso.
- Script de banco (`script-banco.sql`), coleção do **Postman** e documento de evidências com as requisições testadas.

---

#### Mão na Massa 2 — Evolução da API com boas práticas

> 📁 [`servicos-web/Mao_Na_Massa/lavacao-api-mnm2/`](./servicos-web/Mao_Na_Massa/lavacao-api-mnm2)

Aprimoramento da API anterior para torná-la **mais robusta, escalável e segura**, com uma arquitetura em camadas.

| Recurso | Implementação |
|---------|---------------|
| 🏗️ Arquitetura em camadas | `controller` → `service` → `repository` |
| 📦 DTOs | DTOs de entrada (`*InputDTO`) e de saída (`*DTO`) |
| 🔄 Conversão de objetos | **ModelMapper 3.2.0** (`ModelMapperConfig`) |
| ✅ Validação | **Jakarta Bean Validation** com mensagens personalizadas |
| ⚠️ Tratamento de erros | `GlobalExceptionHandler`, `RecursoNaoEncontradoException`, `RegraNegocioException` |
| 📖 Documentação | **Swagger / springdoc-openapi 3.0.0** (`OpenApiConfig`) |
| 🔐 Segurança | **Spring Security** com HTTP Basic e perfis `ADMIN` / `USER` |
| ✂️ Menos código repetitivo | **Lombok** |
| 🐳 Implantação | `Dockerfile` *multi-stage*, pronto para nuvem |

📄 Documentação própria do projeto: [`README.md`](./servicos-web/Mao_Na_Massa/lavacao-api-mnm2/README.md)

<details>
<summary><b>🛣️ Endpoints da API</b></summary>

| Recurso | Método | Endpoint | Descrição |
|---------|:------:|----------|-----------|
| **Clientes** | `POST` | `/clientes` | Cria um cliente |
| | `GET` | `/clientes` | Lista todos os clientes |
| | `GET` | `/clientes/{id}` | Consulta um cliente por ID |
| | `PUT` | `/clientes/{id}` | Atualiza um cliente |
| | `DELETE` | `/clientes/{id}` | Remove um cliente |
| **Marcas** | `POST` | `/marcas` | Cria uma marca |
| | `GET` | `/marcas` | Lista todas as marcas |
| | `GET` | `/marcas/{id}` | Consulta uma marca por ID |
| | `PUT` | `/marcas/{id}` | Atualiza uma marca |
| | `DELETE` | `/marcas/{id}` | Remove uma marca |
| **Modelos** | `POST` | `/modelos` | Cria um modelo |
| | `GET` | `/modelos` | Lista todos os modelos |
| | `GET` | `/modelos/{id}` | Consulta um modelo por ID |
| | `PUT` | `/modelos/{id}` | Atualiza um modelo |
| | `DELETE` | `/modelos/{id}` | Remove um modelo |
| **Cores** | `POST` | `/cores` | Cria uma cor |
| | `GET` | `/cores` | Lista todas as cores |
| | `GET` | `/cores/{id}` | Consulta uma cor por ID |
| | `PUT` | `/cores/{id}` | Atualiza uma cor |
| | `DELETE` | `/cores/{id}` | Remove uma cor |
| **Veículos** | `POST` | `/veiculos` | Cria um veículo |
| | `GET` | `/veiculos` | Lista todos os veículos |
| | `GET` | `/veiculos/{id}` | Consulta um veículo por ID |
| | `PUT` | `/veiculos/{id}` | Atualiza um veículo |
| | `DELETE` | `/veiculos/{id}` | Remove um veículo |

**Códigos de resposta:** `200` OK · `201` Created · `204` No Content · `400` Dados inválidos · `401` Não autenticado · `403` Sem permissão · `404` Não encontrado · `409` Regra de negócio violada

</details>

<details>
<summary><b>👤 Usuários de teste (ambiente acadêmico)</b></summary>

| Usuário | Senha | Perfil | Permissões |
|---------|-------|--------|------------|
| `admin` | `admin123` | ADMIN | `GET`, `POST`, `PUT`, `DELETE` |
| `user` | `user123` | USER | Somente `GET` |

> Credenciais fixas, usadas apenas para fins didáticos em ambiente local.

</details>

---

### 🧪 Teste de Software

> 📁 [`teste-de-software/`](./teste-de-software)

#### Mão na Massa — Casos de teste para o Projeto Integrador

Criação de casos de teste para uma funcionalidade do Projeto Integrador **QuizTime IFSC**:

- Escolha e definição da funcionalidade a ser testada.
- Descrição de uma **condição válida** e de uma **condição inválida**.
- Aplicação da técnica de **partição de equivalência**.
- Elaboração de **casos de teste** para cada condição.

📄 Entrega: `Mao_na_Massa_Teste_de_Software_QuizTime_IFSC.xlsx`

---

### 📊 Tópicos Especiais em Informática para Internet

> 📁 [`topicos-especiais-informatica-para-internet/`](./topicos-especiais-informatica-para-internet)

#### Mão na Massa — Análise exploratória do Conceito Enade 2021

Análise dos dados do **Exame Nacional de Desempenho dos Estudantes (Enade) 2021**, aplicando conceitos de **ciência de dados** e **estatística descritiva** em um notebook Python.

| Etapa | Descrição |
|-------|-----------|
| 1️⃣ Importação e inspeção | Carregamento com Pandas, `head()`, `info()` e `describe()` |
| 2️⃣ Limpeza e preparação | Identificação e tratamento de valores faltantes e inconsistentes |
| 3️⃣ Tendência central | Média, mediana e moda |
| 4️⃣ Dispersão | Variância, desvio padrão, amplitude e intervalo interquartílico (IQR) |
| 5️⃣ Visualização | Histograma da distribuição e boxplot para identificar *outliers* |
| 6️⃣ Interpretação | Tendências, assimetria, *outliers* e conclusões |

📓 Notebook: [`Analise_Exploratoria_Enade_2021_Rafael_Agra.ipynb`](./topicos-especiais-informatica-para-internet)
📁 Base de dados: `conceito_enade_2021.xlsx`

---

## 🗂️ Estrutura do Repositório

```text
ifsc-informatica-para-internet-3semestre/
│
├── 📁 desenvolvimento-web-III/
│   └── Mao_Na_Massa/
│       ├── Mao_Na_Massa_1_DWIII.zip          # Código-fonte (HTML, CSS, JS, PHP)
│       └── listar_veiculos_cadastrados.png   # Captura do resultado
│
├── 📁 servicos-web/
│   ├── Atividade_Complementar/
│   │   └── AC SW-ViaCep-CTII.pdf             # Requisições à API ViaCEP
│   └── Mao_Na_Massa/
│       ├── lavacao-api/                      # Mão na Massa 1 — API REST + JPA
│       │   ├── src/main/java/br/edu/ifsc/fln/lavacao/
│       │   │   ├── api/controller/
│       │   │   ├── model/domain/
│       │   │   └── repository/
│       │   ├── script-banco.sql
│       │   ├── lavacao-api.postman_collection.json
│       │   └── MaoNaMassa1_SW_Evidencias_Rafael_Agra.pdf
│       │
│       └── lavacao-api-mnm2/                 # Mão na Massa 2 — API evoluída
│           ├── src/main/java/br/edu/ifsc/fln/lavacao/
│           │   ├── api/controller/
│           │   ├── config/
│           │   ├── dto/
│           │   ├── exceptions/
│           │   ├── model/domain/
│           │   ├── repository/
│           │   ├── security/
│           │   └── service/
│           ├── Dockerfile
│           ├── README.md
│           ├── script-banco.sql
│           ├── lavacao-api-mnm2.postman_collection.json
│           └── MaoNaMassa2_SW_Evidencias_Rafael_Agra.pdf
│
├── 📁 teste-de-software/
│   └── Mao_na_Massa_Teste_de_Software_QuizTime_IFSC.xlsx
│
├── 📁 topicos-especiais-informatica-para-internet/
│   ├── Analise_Exploratoria_Enade_2021_Rafael_Agra.ipynb
│   └── conceito_enade_2021.xlsx
│
└── README.md
```

---

## 🛠️ Tecnologias

| Categoria | Tecnologias |
|-----------|-------------|
| **Front-end** | HTML5, CSS3, JavaScript, AJAX (`XMLHttpRequest`) |
| **Back-end** | PHP, Java 17, Spring Boot 4.1.1 |
| **Persistência** | MySQL, H2 Database, Spring Data JPA, Hibernate |
| **APIs** | REST, JSON, ViaCEP |
| **Bibliotecas Java** | Lombok, ModelMapper, Jakarta Bean Validation, Spring Security, springdoc-openapi (Swagger) |
| **Dados** | Python, Pandas, Matplotlib/Seaborn, Google Colab |
| **Ferramentas** | Maven, Postman, Docker, IntelliJ IDEA, Git e GitHub |

---

## 🚀 Como Executar

<details>
<summary><b>🌐 Desenvolvimento Web III (PHP + AJAX)</b></summary>

**Pré-requisitos:** XAMPP, WAMP ou outro servidor com **Apache + PHP + MySQL**.

1. Extraia `Mao_Na_Massa_1_DWIII.zip` dentro da pasta `htdocs` (XAMPP) ou `www` (WAMP).
2. Inicie o **Apache** e o **MySQL** no painel do servidor.
3. Se necessário, ajuste as credenciais em `dados-conexao.inc.php`.
4. Acesse `http://localhost/Mao_Na_Massa_1_DWIII/home.html`.
5. Cadastre alguns veículos e clique em **“Listar dados de veículos”**.

</details>

<details>
<summary><b>🔌 Serviços Web (Spring Boot)</b></summary>

**Pré-requisito:** **JDK 17**.

```bash
# Entre na pasta do projeto
cd servicos-web/Mao_Na_Massa/lavacao-api-mnm2

# Windows
mvnw spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

Com a aplicação em execução:

| Recurso | Endereço |
|---------|----------|
| API | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Console H2 | http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:db_lavacao`, usuário `sa`, sem senha) |

**Com Docker:**

```bash
docker build -t lavacao-api .
docker run -p 8080:8080 lavacao-api
```

> Para testar no Postman, importe o arquivo `*.postman_collection.json` da pasta do projeto.

</details>

<details>
<summary><b>📊 Tópicos Especiais (Notebook Python)</b></summary>

1. Abra o [Google Colab](https://colab.research.google.com) e faça upload de `Analise_Exploratoria_Enade_2021_Rafael_Agra.ipynb`.
2. Envie também o arquivo de dados para o ambiente do Colab.
3. Execute as células em ordem (**Ambiente de execução → Executar tudo**).

Outra opção é rodar localmente com Jupyter:

```bash
pip install pandas matplotlib seaborn openpyxl jupyter
jupyter notebook
```

</details>

---

## 🔗 Outros Semestres

| Semestre | Repositório |
|:--------:|-------------|
| 1º | [ifsc-informatica-para-internet-1semestre](https://github.com/rafaelagra/ifsc-informatica-para-internet-1semestre) |
| 2º | [ifsc-informatica-para-internet-2semestre](https://github.com/rafaelagra/ifsc-informatica-para-internet-2semestre) |
| **3º** | **ifsc-informatica-para-internet-3semestre** *(este repositório)* |

---

## 👨‍💻 Autor

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/rafaelagra">
        <img src="https://github.com/rafaelagra.png" width="100" style="border-radius:50%" alt="Foto de Rafael Agra"/><br/>
        <sub><b>Rafael Agra</b></sub>
      </a><br/>
      <sub>Estudante de Informática para Internet — IFSC</sub>
    </td>
  </tr>
</table>

---

<div align="center">

📚 *Projeto desenvolvido para fins acadêmicos no Instituto Federal de Santa Catarina (IFSC).*

</div>
