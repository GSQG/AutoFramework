# AutoFramework (API + UI)

RestAssured + Selenium + Cucumber (JUnit Platform) + Allure + Xray en un solo proyecto.

Las credenciales de sauce demo y json placeholder son publicas y de prueba, no se toma datos personales ni privados

## Cómo corre

```bash
mvn test                                    #todo (@api or @ui)
mvn test -Dcucumber.filter.tags="@api"      #solo API
mvn test -Dcucumber.filter.tags="@ui"       #solo UI
mvn test -Dcucumber.filter.tags="@ui" -Dheadless=true   #UI sin ventana, osea oculto
mvn test -Dcucumber.filter.tags="@auth"     #solo auth.feature
mvn allure:serve                            #reporte Allure, aunque se puede concatenar asi sale todo de uno solo
```

## Reglas para que no se chanquen

1. **Todo feature lleva `@api` o `@ui`** (arriba del `Característica:`). Los hooks de cada
   lado están amarrados a ese tag: sin tag, no corre ningún hook y el escenario falla raro.
2. Los textos de los steps no se pueden repetir entre `steps/api`, `steps/ui` y `steps/db`.
   Cucumber lanza `DuplicateStepDefinitionException`. Si necesitas uno parecido, cambia el texto
   (ej. "... sauce {string}").
3. Hay UNA sola `ConfigReader`, `XrayUploader` y `junit-platform.properties`.
4. La ruta del JSON de Xray (`xray.report.path` en `config.properties`) debe ser igual al
   `json:` de `junit-platform.properties`.
5. `DriverFactory` usa un driver estático: no ejecutar en paralelo sin pasarlo a `ThreadLocal`.

## Mezclar API + UI en un escenario

Pon los dos tags (`@api @ui`) y usa el `TestContext` (se inyecta solo por constructor):

```gherkin
#language: es
@api @ui
Escenario: Dato del API usado en la UI
Dado que configuro la URL "https://dummyjson.com/users/1"
Cuando realizo una petición GET
Entonces guardo el valor del campo "username" como "usuario"
Dado que estoy en la pagina de login sauce "https://www.saucedemo.com"
Y ingreso el usuario sauce desde la variable "usuario"
```

Para usarlo en otra clase de steps: `public MisSteps(TestContext ctx) { this.ctx = ctx; }`.

## Estructura

```
src/test/java
├─ com/automation/runners/TestRunner.java   # único runner (glue = com.automation)
├─ com/automation/hooks/                    # ApiHooks (@api), UiHooks (@ui), GlobalHooks (Xray)
├─ com/automation/steps/api|ui|db/          # steps por tipo; db compartido
├─ core/    ApiConfig, DriverFactory
├─ pages/   LoginPage, SaucePage
└─ utils/   ConfigReader, TokenManager, DbUtils, XrayUploader
src/test/resources
├─ features/api/*.feature   (@api)
├─ features/ui/*.feature    (@ui)
├─ config.properties
└─ junit-platform.properties
```
