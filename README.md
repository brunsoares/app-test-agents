# Projeto App (Gemma)

Este projeto é uma aplicação Java desenvolvida com **Spring Boot**, utilizando a **Arquitetura Hexagonal** (também conhecida como *Ports and Adapters*) para gerenciar informações de produtos.

## 🏗 Arquitetura

O projeto segue os princípios da Arquitetura Hexagonal, separando a lógica de negócio da infraestrutura externa:

- **`app` (Core):** Contém a lógica de negócio principal, serviços, entidades de domínio (como `Product`) e interfaces. É independente de tecnologias externas.
- **`adapters` (Infraestrutura):** Implementa as entradas e saídas do sistema:
    - **`api`:** Interface REST para interação via HTTP.
    - **`cli`:** Interface de linha de comando para interação via terminal.
    - **`db`:** Camada de persistência utilizando o banco de dados H2.

## 🛠 Tecnologias e Regras Utilizadas

- **Linguagem:** Java 17
- **Framework:** Spring Boot
- **Gerenciador de Dependências:** Maven
- **Banco de Dados:** H2 (In-memory)
- **Testes:** JUnit 4 e Mockito
- **Padrões:** Arquitetura Hexagonal, Injeção de Dependência, Princípios SOLID.

## 🧪 Testes Automatizados

O projeto possui uma suíte de testes organizada seguindo a estrutura do código fonte:
- **Testes de Unidade:** Validam a lógica de negócio nos serviços e entidades.
- **Testes de Integração:** Validam a comunicação entre os adaptadores e o core da aplicação.

Os testes podem ser executados via Maven:
```bash
mvn test
```

## 🚀 Como iniciar o projeto localmente

### Pré-requisitos
- JDK 17 ou superior instalado.
- Maven instalado e configurado no PATH.

### Passos para execução

1. **Clone o repositório:**
   ```bash
   git clone <url-do-repositorio>
   cd <diretorio-do-projeto>
   ```

2. **Construa o projeto:**
   ```bash
   mvn clean install
   ```

3. **Execute a aplicação:**
   ```bash
   mvn spring-boot:run
   ```

A aplicação estará disponível por padrão no endereço `http://localhost:8080`.
