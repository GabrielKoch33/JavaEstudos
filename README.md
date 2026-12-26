# ☕ Java

> Repositório pessoal de estudos em Java 21, com exercícios de curso, listas próprias e pequenos projetos de console em evolução.

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square&logo=apachemaven)
![Status](https://img.shields.io/badge/Status-Em%20progresso-yellow?style=flat-square)

---

## 🎯 Objetivo

Documentar minha evolução na linguagem Java, servir como material de consulta rápida e aplicar os conceitos aprendidos em exercícios e pequenos projetos.

---

## 🗂️ Organização

```text
src/main/java/org/gabriel/
├── devdojo/    # exercícios do curso DevDojo (sintaxe, POO, collections, generics e lambdas)
└── pessoal/    # exercícios próprios: listas, exceções, ecommerce e listaClaude
```

- `devdojo/sintaxejava/`: fundamentos, operadores, condicionais, loops, arrays e matrizes.
- `devdojo/poo/`: classes, encapsulamento, herança, polimorfismo, interfaces, classes abstratas, enums, exceptions, records, optional e classes internas.
- `devdojo/colections/`: `equals`, `hashCode`, `Comparator`, `Comparable`, ordenação e `Iterator`.
- `devdojo/generics/` e `devdojo/lambdas/`: generics, wildcards, lambdas e interfaces funcionais.
- `pessoal/ecommerce/`: pequeno projeto de console com produtos, estoque, carrinho e pedido.
- `pessoal/excecoes/`: exceções checked/unchecked, exceções personalizadas, `try-with-resources` e novas tentativas.
- `pessoal/lista1/`, `lista2/`, `lista3/`: listas de exercícios de lógica, arrays, POO e classes extras.
- `pessoal/listaClaude/`: exercícios organizados por nível, de fundamentos e arrays até herança/polimorfismo, interfaces, enums, wrappers e pequenos projetos.

---

## 🚀 Como executar

Requisitos: **JDK 21** e **Maven**. O `pom.xml` já configura Java 21 e `--enable-preview`.

```bash
# compilar
mvn compile

# executar uma classe com main (ou rode pela IDE)
java --enable-preview -cp target/classes org.gabriel.pessoal.ecommerce.Main
```

---

## 🗺️ Trilha de Aprendizado (roadmap.sh)

### 1. 🔤 Learn the Basics (Fundamentos)
- [x] Basic Syntax & Variables / Scopes
- [x] Data Types & Type Casting
- [x] Conditionals (`if`, `switch`)
- [x] Loops (`for`, `while`, `do-while`)
- [x] Arrays & Strings / Methods
- [x] Math Operations & Lifecycle of a Program

### 2. 🧩 Basics of OOP & More about OOP (Orientação a Objetos)
- [x] Classes, Objects, Attributes & Methods
- [x] Access Specifiers & `static` Keyword
- [x] Abstração, Encapsulamento, Herança e Polimorfismo
- [x] Interfaces, Classes Abstratas & Nested Classes
- [x] Method Overloading / Overriding & Binding (Static vs Dynamic)
- [x] Enums, `final` Keyword, Initializer Blocks & Pass by Value/Reference
- [x] Records & Object Lifecycle
- [x] Packages
- [ ] Method Chaining
- [ ] Annotations (além de `@Override`)

### 3. 📦 Collections Framework & Generics
- [x] Generics & Generic Collections
- [x] Array vs ArrayList
- [x] Map (uso básico em exercícios)
- [ ] Set
- [ ] Queue, Stack & Deque
- [x] Iterator & Optionals

### 4. ⚙️ Conceitos Intermediários e Avançados
- [x] **Exception Handling:** `try-catch`, Checked/Unchecked exceptions, custom exceptions
- [x] **Functional Programming:** Lambda Expressions, Functional Interfaces
- [ ] **Functional Programming:** High Order Functions, Streams API
- [x] **I/O Operations:** leitura de arquivos com `FileReader` e `Files`
- [ ] **I/O Operations:** Input/Output Streams
- [ ] **Concurrency & Memory:** Threads, Virtual Threads (Java 21+), Java Memory Model, `volatile` keyword
- [ ] **Outros:** Modules, Date and Time API, Regular Expressions, Cryptography, Networking

### 5. 🛠️ Build Tools & Documentation
- [x] Build Tools: Maven
- [ ] Documentation: Javadoc

### 6. 🗄️ Database Access & Persistence
- [ ] JDBC (Java Database Connectivity)
- [ ] ORM: Hibernate / EBean
- [ ] Spring Data JPA

### 7. 🧪 Testing (Testes de Software)
- [ ] **Unit Testing:** JUnit 5
- [ ] **Mocking:** Mockito
- [ ] **Integration Testing:** REST Assured / JMeter
- [ ] **Behavior Testing (BDD):** Cucumber-JVM

### 8. 🌐 Web Frameworks & Dependency Injection
- [ ] **Spring / Spring Boot** *(Recomendado)*

---

## 🛠️ Tecnologias e Ferramentas

- Linguagem: Java 21
- IDE: IntelliJ IDEA
- Gerenciador de dependências: Maven
- Versionamento: Git e GitHub
