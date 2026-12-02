# com.automation.exercise.groove

Automação de testes BDD (Cucumber + TestNG) com cenários de UI (Selenium WebDriver) e de API (REST Assured).

## Stack

| Ferramenta | Versão |
|---|---|
| Java | 17+ |
| Maven | 3.9+ |
| Cucumber-JVM | 8.1.0 |
| TestNG | 7.12.0 |
| Selenium | 4.54.0 |
| REST Assured | 6.3.0 |
| Datafaker | 2.7.0 |

## Pré-requisitos

- JDK 17 ou superior
- Maven 3.9 ou superior
- Google Chrome instalado

Não é necessário baixar o ChromeDriver: o Selenium Manager (embutido no Selenium 4) baixa automaticamente o driver compatível com o Chrome instalado.

## Estrutura

```
src/test/java/com/automation/exercise/groove
├── TestRunner.java   # runner Cucumber + TestNG
├── pages/            # page objects (UI e API)
├── steps/            # step definitions
└── support/          # DriverFactory e hooks
src/test/resources/features   # arquivos .feature
```

## Execução

```bash
mvn clean test
```

Para executar o Chrome em modo headless:

```bash
mvn clean test -Dheadless=true
```

Também é possível executar a classe `TestRunner` pela IDE (Run as > TestNG Test).

Relatórios gerados em `target/cucumber-report.html` e `target/cucumber-report.json`.
