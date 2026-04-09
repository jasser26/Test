# UI Login Automation

Proyecto de automatizacion UI para `https://practicetestautomation.com/practice-test-login/` usando Java, Maven, JUnit 5 y Selenium.

## Requisitos

- JDK 8
- Maven 3.9+
- Google Chrome o Microsoft Edge instalado
- Acceso a internet para descargar dependencias y el driver del navegador

## Stack

- Java 8
- JUnit 5
- Selenium WebDriver 4.8.3
- WebDriverManager
- AssertJ

## Cobertura

Se implementan los 3 casos obligatorios:

- Positive LogIn
- Negative username
- Negative password

## Diseño

- `pages`: Page Objects para encapsular selectores y acciones
- `domain/LoginRules`: pieza programable que recibe `username/password` y devuelve la expectativa del escenario
- `tests`: prueba parametrizada que cubre los 3 escenarios
- `support`: manejo base del driver y screenshots en fallo

## Ejecucion local

Desde la raiz del proyecto:

```bash
mvn clean test
```

Si el repositorio Maven local da problemas de permisos, ejecuta:

```bash
mvn "-Dmaven.repo.local=.m2repo" clean test
```

Para abrir el navegador visible:

```bash
mvn clean test -Dheadless=false
```

Para dejar cada caso abierto unos segundos y revisarlo visualmente:

```bash
mvn clean test -Dheadless=false -DdemoPauseMillis=3000
```

Para usar Edge:

```bash
mvn clean test -Dbrowser=edge
```

## Reportes y artefactos

- Resultados JUnit XML: `target/surefire-reports`
- Screenshots al fallar una prueba: `target/screenshots`

Para generar reporte HTML:

```bash
mvn surefire-report:report
```

Salida:

- `target/site/surefire-report.html`

## Decisiones tecnicas

- Se usan selectores estables basados en `id`, `className` y `linkText`
- Se usan esperas explicitas centralizadas en `BasePage`
- No se usan sleeps fijos para sincronizacion
- La validacion exitosa comprueba URL, texto y visibilidad de `Log out`
- La solucion queda preparada para ejecucion headless y data-driven
- `demoPauseMillis` existe solo para revision visual manual

## Supuestos

- Chrome es el navegador por defecto
- El sitio de practica esta disponible durante la ejecucion
- WebDriverManager resolvera el driver adecuado en la primera ejecucion
