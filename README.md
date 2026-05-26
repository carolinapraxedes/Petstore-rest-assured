# Rest Assured Petstore

Projeto de automacao de testes de API em Java para a Swagger Petstore.

## Stack

- Java 17
- Maven
- JUnit 5
- Rest Assured
- Jackson
- Allure Report

## Estrutura do projeto

```text
src
|-- main
|   `-- java
|       `-- io/petstore/model
`-- test
    |-- java
    |   `-- io/petstore
    |       |-- client
    |       |-- config
    |       |-- factory
    |       `-- test
    `-- resources
        `-- allure.properties
```

## O que esta coberto

### Pet

- Criar pet
- Buscar pet por ID
- Atualizar pet
- Buscar pets por status
- Buscar pets por tags
- Atualizar pet via form
- Upload de imagem
- Deletar pet

### Store

- Consultar inventario
- Criar pedido
- Buscar pedido por ID
- Deletar pedido

### User

- Criar usuario
- Criar usuarios com array
- Criar usuarios com list
- Buscar usuario por username
- Atualizar usuario
- Login
- Logout
- Deletar usuario

## Execucao com Maven

### Pre-requisitos

1. Java 17 instalado e configurado no `PATH`
2. Maven instalado e configurado no `PATH`

Para validar:

```bash
java -version
mvn -version
```

### Executar os testes

Executar toda a suite:

```bash
mvn clean test
```

Executar uma classe especifica:

```bash
mvn -Dtest=PetApiTest test
```

Executar um metodo especifico:

```bash
mvn -Dtest=PetApiTest#shouldCreatePetSuccessfully test
```

### Gerar e abrir o Allure

Depois da execucao dos testes, os resultados brutos ficam em:

```text
target/allure-results
```

Gerar o relatorio HTML:

```bash
mvn allure:report
```

Abrir o relatorio localmente:

```bash
mvn allure:serve
```

O comando `allure:serve` gera o relatorio e sobe uma pagina local temporaria no navegador.

## Execucao com Docker

### Pre-requisitos

- Docker Desktop instalado e em execucao

### Build da imagem

```bash
docker compose build --no-cache
```

### Executar os testes

Executar toda a suite:

```bash
docker compose run --rm tests
```

Executar uma classe especifica:

```bash
docker compose run --rm tests mvn -Dtest=PetApiTest test
```

Executar um metodo especifico:

```bash
docker compose run --rm tests mvn -Dtest=PetApiTest#shouldCreatePetSuccessfully test
```

Os artefatos de teste e resultados do Allure ficam persistidos na pasta local:

```text
target/
```

As dependencias baixadas pelo Maven ficam em um volume Docker nomeado para acelerar as proximas execucoes.

### Gerar e visualizar o Allure

Depois de executar os testes no container:

```bash
docker compose run --rm allure-report
```

O relatorio HTML sera gerado em:

```text
target/site/allure-maven-plugin
```

Observacao:

- O `allure:serve` nao e a melhor opcao dentro do container, porque ele sobe um servidor temporario dentro do ambiente Docker
- Abrir o `index.html` direto no navegador pode deixar a tela travada em `Loading...`, porque o Allure carrega arquivos JSON dinamicamente

Para visualizar corretamente com Docker, suba um servidor HTTP para o relatorio:

```bash
docker compose up -d allure-ui
```

Depois abra:

```text
http://localhost:9090
```

Para parar o servidor:

```bash
docker compose stop allure-ui
```

## O que o Allure mostra

- Status dos testes
- Tempo de execucao
- Historico por classe e cenario
- Stack trace de falhas
- Request e response das chamadas HTTP feitas com Rest Assured

## Observacoes

- A API usada neste projeto e publica: [Swagger Petstore](https://petstore.swagger.io/)
- O contrato atual da API esta disponivel em: [swagger.json](https://petstore.swagger.io/v2/swagger.json)
- Alguns cenarios podem sofrer instabilidade eventual por dependerem de um servico publico compartilhado
