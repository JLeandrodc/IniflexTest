# IniflexTestePro

Projeto Java (Maven) implementando o teste prático solicitado

## Tecnologias
- Java 17
- Maven
- JUnit 5 para testes

## Estrutura principal
- `com.iniflex.model` — classes `Pessoa`, `Funcionario`, `Funcao`
- `com.iniflex.service` — `FuncionarioService`
- `com.iniflex.util` — `Formatador` para data e moeda
- `com.iniflex.Principal` — classe main que executa os requisitos
- `src/test` — testes com JUnit

## Como executar
Requisitos: Java 17 e Maven instalados.

1. Para compilar:
```bash
mvn clean compile
```

2. Para rodar os testes:
```bash
mvn test
```

3. Para executar a aplicação:
```bash
mvn exec:java -Dexec.mainClass="com.iniflex.Principal"
```
(ou importe o projeto no Eclipse/IntelliJ como Maven project e execute `com.iniflex.Principal`)

## By: José Leandro Frota