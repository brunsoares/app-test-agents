# App - Gerenciamento de Produtos

## Sobre o Projeto

Este é um projeto Java que implementa um sistema simples de gerenciamento de produtos com **adapters** (adaptadores) para diferentes tipos de persistência de dados. O projeto demonstra os princípios de **Design Patterns**, especialmente o padrão **Adapter**, permitindo trocar facilmente a camada de persistência sem alterar a lógica de negócio.

---

## Arquitetura do Projeto

### 📁 Estrutura de Pastas

```
src/main/java/
├── com/
│   └── brunsoares/
│       ├── adapters/
│       │   ├── api/              # API Spring Boot
│       │   ├── cli/             # Adapter para linha de comando
│       │   └── db/              # Adapter para banco de dados (H2)
│       └── app/
│           ├── Main.java         # Classe principal com demonstração
│           └── product/          # Modelo de Produto, interfaces e serviços
```

---

## Funcionalidades

| Operação | Descrição | Método |
|----------|-----------|--------|
| **Criar** | Adiciona um novo produto ao banco de dados | `create()` |
| **Ler** | Busca um produto pelo ID | `get()` |
| **Atualizar** | Modifica atributos do produto (preço) | `update()` |
| **Ativar** | Muda o status para ENABLED | `enable()` |
| **Desativar** | Muda o status para DISABLED | `disable()` |

### Atributos do Produto

- **id**: Identificador único (gerado automaticamente via UUID)
- **name**: Nome do produto
- **price**: Preço do produto
- **status**: Status do produto (ENABLED/DISABLED)

---

## Design Patterns Utilizados

### 🔄 Adapter Pattern

```java
public interface ProductPersistence {
    ProductImpl save(ProductImpl product);
    ProductImpl get(String id);
}
```

Isso permite trocar facilmente a implementação sem alterar o código do **ProductService**.

### 📦 Service Layer Pattern

```java
public class ProductService implements ProductServiceImpl {
    private final ProductPersistence productPersistence;
    
    public ProductService(ProductPersistence productPersistence) { ... }
}
```

---

## Dependências

| Biblioteca | Versão | Finalidade |
|------------|--------|-------------|
| **Spring Boot** | 4.1.1 | Framework web e injeção de dependência |
| **H2 Database** | 2.5.250 | Banco de dados em memória para testes |
| **JUnit** | 4.13.2 | Framework de testes |
| **Mockito** | 5.24.0 | Mocking para testes |

### JDK

- **Versão**: Java 17 ou superior

## Execução Local

### Pré-requisitos

1. **Java 17+** instalado no sistema
2. **Maven 3.6+** instalado e configurado

### Instalação

```bash
git clone <URL-do-repositorio>
cd app/agents/qwen
```

### Executar com Maven

```bash
mvn clean compile test
mvn clean package
java -cp target/app-1.0-SNAPSHOT.jar com.brunsoares.app.Main CLI create create null ProdutoTeste 99.99
```

---

## Exemplos de Uso CLI

#### 1. Criar um produto:

```bash
mvn compile
java -cp target/classes:target/app-1.0-SNAPSHOT.jar com.brunsoares.app.Main CLI create create null ProdutoTeste 99.99
```

**Saída:**
```
Product created: c65d3587-f24d-4f9c-ab32-d7a7e1c1c3b8, Name: ProdutoTeste, Price: 99.9, Status: DISABLED
```

#### 2. Buscar um produto pelo ID:

```bash
java -cp target/classes:target/app-1.0-SNAPSHOT.jar com.brunsoares.app.Main CLI get c65d3587-f24d-4f9c-ab32-d7a7e1c1c3b8 0.0
```

#### 3. Atualizar preço:

```bash
java -cp target/classes:target/app-1.0-SNAPSHOT.jar com.brunsoares.app.Main CLI update c65d3587-f24d-4f9c-ab32-d7a7e1c1c3b8 149.99
```

#### 4. Ativar produto:

```bash
java -cp target/classes:target/app-1.0-SNAPSHOT.jar com.brunsoares.app.Main CLI enable c65d3587-f24d-4f9c-ab32-d7a7e1c1c3b8 0.0
```

#### 5. Desativar produto:

```bash
java -cp target/classes:target/app-1.0-SNAPSHOT.jar com.brunsoares.app.Main CLI disable c65d3587-f24d-4f9c-ab32-d7a7e1c1c3b8 0.0
```

---

## Testes Automatizados

### Executar Testes com Maven:

```bash
mvn test
```

### Estrutura dos Testes:

| Arquivo de Teste | Classe Testada | Cobertura |
|------------------|----------------|-----------|
| `ProductServiceImplTest.java` | ProductService | ✅ Completo |
| `ProductH2Test.java` | ProductH2 Adapter | ✅ CRUD completo |
| `ProductCliTest.java` | ProductCli Adapter | ✅ Operações CLI |

---

## Configuração do Projeto (pom.xml)

### Dependências Principais no pom.xml:

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
    </dependency>
    <dependency>
        <groupId>junit</groupId>
        <artifactId>junit</artifactId>
        <version>4.13.2</version>
        <scope>test</scope>
    </dependency>
    <dependency>
        <groupId>org.mockito</groupId>
        <artifactId>mockito-core</artifactId>
        <version>5.24.0</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

## Extensão do Projeto

### Adicionar novo Adapter de Persistência:

1. **Implementar a interface `ProductPersistence`:**

```java
public class NovoAdapter implements ProductPersistence {
    @Override
    public ProductImpl save(ProductImpl product) { ... }
    @Override
    public ProductImpl get(String id) { ... }
}
```

2. **Registrar na aplicação Spring (opcional):**

```java
@Bean
public ProductPersistence novoAdapter() {
    return new NovoAdapter();
}
```

O serviço de negócio (`ProductService`) continuará funcional sem alterações.

---

## License

Este projeto é um estudo sobre o padrão **Adapter** em Java.

**Autor:** Bruno Soares  
**Ano:** 2024-2025