# Ranking dos Piores Superpoderes

Este projeto é uma aplicação Spring Boot que apresenta um ranking dos piores superpoderes. A aplicação permite visualizar uma lista de superpoderes, suas descrições e níveis de inutilidade.

## Estrutura do Projeto

```
demo
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── demo
│   │   │               ├── DemoApplication.java
│   │   │               ├── controller
│   │   │               │   └── SuperpoderController.java
│   │   │               ├── model
│   │   │               │   └── Superpoder.java
│   │   │               └── repository
│   │   │                   └── SuperpoderRepository.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── templates
│   │           └── index.html
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── demo
│                       └── DemoApplicationTests.java
├── pom.xml
└── README.md
```

## Configuração do Ambiente

1. **Clone o repositório:**
   ```bash
   git clone <URL_DO_REPOSITORIO>
   cd demo
   ```

2. **Instale as dependências:**
   Certifique-se de ter o Maven instalado e execute:
   ```bash
   mvn install
   ```

3. **Configuração do Banco de Dados:**
   Configure as propriedades do banco de dados no arquivo `src/main/resources/application.properties`.

4. **Execute a aplicação:**
   Para iniciar a aplicação, execute:
   ```bash
   mvn spring-boot:run
   ```

## Acessando a Aplicação

Após iniciar a aplicação, você pode acessá-la em `http://localhost:8080` para visualizar o ranking dos piores superpoderes.

## Contribuições

Contribuições são bem-vindas! Sinta-se à vontade para abrir issues ou pull requests.