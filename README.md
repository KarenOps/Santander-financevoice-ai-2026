<div align="center">

# 🎙️💳 Santander FinanceVoice AI 2026

### API inteligente de finanças pessoais com **Spring Boot + Spring AI**

Uma aplicação que transforma linguagem natural — inclusive **comandos de voz** — em ações reais de controle financeiro.

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring_AI-2.0.0--M4-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![H2](https://img.shields.io/badge/H2-Database-09476B?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-Optional-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

**Projeto desenvolvido como evolução prática do desafio de Spring AI do Santander Bootcamp 2026.**

</div>

---

## 📌 Sobre o projeto

O **Santander FinanceVoice AI** é uma API de orçamento pessoal que combina uma arquitetura organizada em camadas com recursos de Inteligência Artificial.

A aplicação consegue receber um comando financeiro em texto ou áudio, interpretar a intenção da pessoa usuária e utilizar **Tool Calling** para executar operações reais, como:

- registrar uma despesa;
- registrar uma receita;
- listar transações;
- filtrar transações por categoria;
- consultar o saldo financeiro;
- gerar um resumo mensal;
- responder por áudio.

O objetivo deste projeto não é apenas "conversar com uma IA". A IA funciona como uma **interface inteligente para os casos de uso reais da aplicação**.

---

## ✨ Evoluções implementadas

Além do fluxo principal proposto no desafio, este projeto adiciona algumas melhorias para deixá-lo mais fácil de testar e mais completo para portfólio:

| Evolução | Descrição |
|---|---|
| 📊 **Resumo financeiro** | Calcula receitas, despesas, saldo e quantidade de transações |
| 🗓️ **Resumo mensal** | Permite consultar os dados de um mês específico |
| 💬 **Assistente por texto** | Facilita os testes do Tool Calling sem precisar gravar áudio |
| ✅ **Validação de entrada** | Impede descrição vazia, valor zero ou dados inválidos |
| 🧾 **Auditoria simples** | Cada transação registra automaticamente data e hora de criação |
| 🧱 **Arquitetura em camadas** | Domínio, aplicação e infraestrutura separados |
| 💾 **H2 por padrão** | O projeto pode iniciar sem instalar banco de dados |
| 🐬 **MySQL opcional** | Inclui `compose.yml` e profile específico para MySQL |
| 🧪 **Teste de domínio** | Inclui testes básicos das regras da entidade de transação |
| 🔐 **Proteção de segredo** | A chave da OpenAI é lida por variável de ambiente e não fica no código |

---

## 🧠 Fluxo principal

```mermaid
flowchart LR
    U[👤 Usuário] -->|áudio| STT[🎙️ Speech-to-Text]
    U -->|texto| CHAT[🤖 ChatClient]
    STT --> CHAT
    CHAT --> TOOLS[🛠️ Tool Calling]
    TOOLS --> UC[⚙️ Casos de Uso]
    UC --> DB[(💾 Banco de Dados)]
    DB --> UC
    UC --> CHAT
    CHAT --> TTS[🔊 Text-to-Speech]
    CHAT --> JSON[💬 Resposta em texto]
    TTS --> AUDIO[🎧 Resposta em MP3]
```

### Passo a passo

1. A pessoa envia um **texto** ou um **arquivo de áudio**.
2. No fluxo de áudio, o Spring AI realiza a **transcrição**.
3. O `ChatClient` interpreta a intenção.
4. O modelo escolhe uma ferramenta registrada com `@Tool`.
5. O caso de uso executa a operação real.
6. A informação é persistida/consultada no banco.
7. A IA formula uma resposta.
8. No endpoint de voz, a resposta é convertida para **MP3**.

---

## 🏗️ Arquitetura

A organização segue a ideia de manter as regras de negócio separadas de detalhes de framework e infraestrutura.

```text
src/main/java/com/santander/financevoice
│
├── domain
│   ├── Category.java
│   ├── FinancialSummary.java
│   ├── FinancialTransaction.java
│   ├── TransactionRepository.java
│   └── TransactionType.java
│
├── application
│   ├── CreateTransactionUseCase.java
│   ├── GetFinancialSummaryUseCase.java
│   ├── GetMonthlySummaryUseCase.java
│   ├── ListTransactionsUseCase.java
│   └── TransactionOutput.java
│
└── infrastructure
    ├── ai
    │   ├── FinanceAssistantService.java
    │   └── VoiceAssistantService.java
    │
    ├── http
    │   ├── ApiExceptionHandler.java
    │   ├── AssistantController.java
    │   ├── AssistantRequest.java
    │   ├── AssistantResponse.java
    │   ├── CreateTransactionRequest.java
    │   ├── InfoController.java
    │   └── TransactionController.java
    │
    └── persistence
        ├── JpaTransactionEntity.java
        ├── JpaTransactionRepositoryAdapter.java
        └── SpringDataTransactionRepository.java
```

### Responsabilidades

- **Domain** → regras e conceitos centrais do negócio.
- **Application** → casos de uso e orquestração.
- **Infrastructure** → REST, Spring AI, JPA e integrações externas.

---

## 🛠️ Tecnologias

- **Java 17+**
- **Spring Boot 4**
- **Spring AI**
- **OpenAI**
- **ChatClient**
- **Tool Calling**
- **Speech-to-Text**
- **Text-to-Speech**
- **Spring Web**
- **Spring Data JPA**
- **Bean Validation**
- **H2 Database**
- **MySQL** opcional
- **Maven**
- **JUnit 5**

---

## 🤖 Ferramentas disponibilizadas para a IA

Os casos de uso abaixo são expostos ao modelo através de `@Tool`.

### `create-transaction`

Cria uma nova receita ou despesa.

### `list-all-transactions`

Lista todas as transações.

### `list-transactions-by-category`

Consulta transações de uma categoria específica.

### `get-financial-summary`

Calcula:

- total de receitas;
- total de despesas;
- saldo;
- quantidade de transações.

### `get-monthly-summary`

> ⭐ **Melhoria adicionada neste projeto**

Gera o mesmo resumo considerando apenas um ano e mês informados.

---

## 💰 Categorias disponíveis

```text
FOOD
TRANSPORT
HOUSING
HEALTH
EDUCATION
LEISURE
SALARY
SHOPPING
SERVICES
OTHER
```

Tipos de transação:

```text
INCOME
EXPENSE
```

> O valor da transação é sempre positivo. Quem define se ele aumenta ou diminui o saldo é o `TransactionType`.

---

# 🚀 Como executar

## 1. Pré-requisitos

Para rodar o projeto, você precisa de:

- **JDK 17 ou superior**
- uma IDE como **VS Code** ou IntelliJ;
- **Maven** para execução pelo terminal;
- uma chave da OpenAI **somente se quiser testar os endpoints de IA**.

O restante da API pode ser estudado e executado localmente com o banco H2.

---

## 2. Abra o projeto

No VS Code:

```text
File → Open Folder → santander-financevoice-ai-2026
```

Abra a classe:

```text
src/main/java/com/santander/financevoice/FinanceVoiceApplication.java
```

e execute o método `main`.

Se estiver usando terminal:

```bash
mvn spring-boot:run
```

A aplicação inicia em:

```text
http://localhost:8080
```

Teste rapidamente:

```text
GET http://localhost:8080/
```

Resposta esperada:

```json
{
  "application": "Santander FinanceVoice AI 2026",
  "status": "online",
  "docs": "Consulte o README.md para exemplos de uso"
}
```

---

# 🔑 Configurando a OpenAI

> ⚠️ **Nunca coloque sua chave real dentro do `application.properties`, README ou GitHub.**

O projeto utiliza a variável:

```text
OPENAI_API_KEY
```

### Windows PowerShell

```powershell
$env:OPENAI_API_KEY="sua-chave-aqui"
```

### Windows CMD

```cmd
set OPENAI_API_KEY=sua-chave-aqui
```

### Linux / macOS

```bash
export OPENAI_API_KEY="sua-chave-aqui"
```

Depois, inicie a aplicação **no mesmo terminal**.

Sem uma chave válida, os endpoints REST de transações podem ser utilizados normalmente, mas chamadas aos modelos da OpenAI não funcionarão.

---

# 🗃️ Banco de dados

## Opção 1 — H2 (mais fácil)

Essa é a configuração padrão.

Você **não precisa instalar banco nem usar Docker**.

Console H2:

```text
http://localhost:8080/h2-console
```

Configuração:

```text
JDBC URL: jdbc:h2:mem:financevoice
User: sa
Password: deixe vazio
```

> Como é um banco em memória, os dados são perdidos quando a aplicação é encerrada.

---

## Opção 2 — MySQL com Docker

O projeto também possui um `compose.yml`.

Suba o banco:

```bash
docker compose up -d
```

Depois inicie a aplicação com o profile `mysql`:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

Configuração utilizada:

```text
Host: localhost
Porta: 3307
Database: financevoice
User: app
Password: app
```

---

# 🌐 Endpoints REST

## Criar transação

```http
POST /api/transactions
Content-Type: application/json
```

Exemplo de despesa:

```json
{
  "description": "Almoço",
  "amount": 38.90,
  "category": "FOOD",
  "type": "EXPENSE"
}
```

Exemplo de receita:

```json
{
  "description": "Salário",
  "amount": 3500.00,
  "category": "SALARY",
  "type": "INCOME"
}
```

---

## Listar todas as transações

```http
GET /api/transactions
```

---

## Filtrar por categoria

```http
GET /api/transactions/category/FOOD
```

---

## Resumo financeiro geral

```http
GET /api/transactions/summary
```

Exemplo:

```json
{
  "income": 3500.00,
  "expenses": 38.90,
  "balance": 3461.10,
  "transactionCount": 2
}
```

---

## Resumo mensal

```http
GET /api/transactions/summary/2026/8
```

Retorna apenas as transações de agosto de 2026.

---

# 💬 Assistente com IA por texto

> Requer `OPENAI_API_KEY`.

```http
POST /api/assistant/text
Content-Type: application/json
```

Exemplo:

```json
{
  "message": "Gastei 59,90 reais em um restaurante"
}
```

A IA poderá identificar:

```text
tipo      -> EXPENSE
categoria -> FOOD
valor     -> 59.90
```

e chamar automaticamente a ferramenta responsável por registrar a transação.

Outro exemplo:

```json
{
  "message": "Qual é o meu saldo atual?"
}
```

Nesse caso, o modelo deve usar a ferramenta de resumo financeiro.

---

# 🎙️ Assistente por voz

> Requer `OPENAI_API_KEY`.

```http
POST /api/assistant/audio
Content-Type: multipart/form-data
```

Campo:

```text
file = arquivo de áudio
```

O fluxo executado é:

```text
Áudio
  ↓
Transcrição
  ↓
ChatClient
  ↓
Tool Calling
  ↓
Caso de uso
  ↓
Resposta em texto
  ↓
Text-to-Speech
  ↓
MP3
```

A resposta do endpoint é um arquivo:

```text
financevoice-response.mp3
```

---

# 🧪 Testando no VS Code

Dentro da pasta:

```text
docs/requests.http
```

há exemplos prontos de requisições.

Se você instalar a extensão **REST Client** no VS Code, é possível executar essas requisições diretamente pelo editor.

Também é possível usar:

- Postman
- Insomnia
- Bruno
- curl

---

# 🧪 Testes automatizados

Execute:

```bash
mvn test
```

O projeto inclui testes simples de domínio, verificando:

- criação de uma transação válida;
- rejeição de transação com valor zero.

---

# 🔐 Segurança

Alguns cuidados foram adotados no projeto:

- chave da OpenAI através de variável de ambiente;
- `.env` ignorado pelo Git;
- nenhuma credencial real deve ser versionada;
- validação dos dados recebidos;
- regra de valor positivo no próprio domínio;
- API não permite salvar descrição vazia.

### Nunca faça isso

```properties
spring.ai.openai.api-key=sk-minha-chave-real
```

principalmente antes de publicar o projeto no GitHub.

---

# 📈 Possíveis próximas evoluções

Algumas ideias para continuar o projeto:

- autenticação com Spring Security e JWT;
- usuários e carteiras separadas;
- orçamento máximo por categoria;
- alertas de gastos excessivos;
- relatórios semanais;
- gráficos em um front-end;
- paginação das transações;
- exclusão e edição de transações;
- testes de integração;
- documentação OpenAPI/Swagger;
- observabilidade;
- armazenamento de arquivos de áudio;
- uso de banco PostgreSQL;
- deploy em nuvem.

---

# 📚 O que foi praticado

Durante este projeto foram exercitados conceitos de:

- APIs REST;
- arquitetura em camadas;
- Domain Driven Design;
- Repository Pattern;
- casos de uso;
- injeção de dependência;
- Spring Data JPA;
- Bean Validation;
- Spring AI;
- integração com modelos de linguagem;
- Prompt Engineering;
- Tool Calling;
- Speech-to-Text;
- Text-to-Speech;
- variáveis de ambiente;
- testes unitários;
- persistência de dados.

---

# 🎓 Contexto acadêmico

Este projeto foi desenvolvido como uma **evolução pessoal do projeto final de Spring AI** apresentado na trilha de Spring Boot da DIO, no contexto do **Santander Bootcamp 2026**.

A proposta original trabalha com uma API de orçamento em que:

1. um áudio é enviado;
2. o áudio é transcrito;
3. a IA identifica a intenção;
4. uma ferramenta/caso de uso real é executado;
5. a aplicação persiste ou consulta transações;
6. a resposta é transformada em áudio.

Nesta versão, o fluxo foi mantido e recebeu recursos adicionais voltados a **validação, facilidade de teste e consulta financeira**.

---

# 🔗 Referências

- DIO Spring Boot Learning Track  
  `https://github.com/digitalinnovationone/dio-spring-boot-learning-track`

- Projeto final — Spring AI  
  `https://github.com/digitalinnovationone/dio-spring-boot-learning-track/tree/main/05-spring-ai`

- Spring AI Reference  
  `https://docs.spring.io/spring-ai/reference/`

- Spring Boot  
  `https://spring.io/projects/spring-boot`

---

<div align="center">

## 💡 Aprendizado

> **A IA não substitui as regras da aplicação: ela atua como uma nova forma de interagir com casos de uso reais.**

Feito como projeto de estudo e portfólio para o **Santander Bootcamp 2026**. 🚀

</div>
