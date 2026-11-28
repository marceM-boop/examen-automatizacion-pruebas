# Examen Final: Automatización de Pruebas y Pipelines CI/CD

Proyecto desarrollado para la asignatura **Automatización de Pruebas**, implementando control de versiones con GitFlow, gestión de dependencias con Maven, suites de pruebas automatizadas con JUnit 5 y tuberías de Integración Continua (CI) y Despliegue Continuo (CD) con GitHub Actions.

---

## 1. Arquitectura y Estrategia de Ramificación (GitFlow)
* **`main`**: Rama de producción con versiones estables y aprobadas.
* **`develop`**: Rama base de integración continua donde convergen las funcionalidades.
* **`feature/*`**: Ramas temporales para desarrollo aislado de configuración y pruebas.
* **`release/*`**: Ramas de estabilización previas al paso a producción.

## 2. Estructura del Proyecto Maven (`pom.xml`)
* `src/main/java/com/iplacex/app/`: Código fuente de la aplicación (`Calculadora.java`).
* `src/test/java/com/iplacex/tests/`: Suites de pruebas segmentadas por etiquetas (`@Tag`):
  * `CalculadoraUnitTest.java` (`@Tag("unitaria")`)
  * `CalculadoraIntegracionTest.java` (`@Tag("integracion")`)
  * `CalculadoraAcceptanceTest.java` (`@Tag("aceptacion")`)
* `.github/workflows/`: Definición de pipelines declarativos (*Pipeline as Code*).

## 3. Instrucciones de Ejecución Local (Maven)
Para ejecutar las pruebas de forma local o por categoría desde la terminal:

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar todas las pruebas
mvn test

# Ejecutar pruebas por suite específica
mvn test -Dgroups="unitaria"
mvn test -Dgroups="integracion"
mvn test -Dgroups="aceptacion"
```

## 4. Pipelines Implementados (GitHub Actions)
1. **Pipeline de Integración Continua (`ci-pipeline.yml`):** Ejecuta secuencialmente *Build*, *Pruebas Unitarias* y *Pruebas de Integración*, publicando los reportes Surefire como artefacto.
2. **Deployment Pipeline y Rollback (`cd-deployment-pipeline.yml`):** Genera el paquete `.jar`, valida el *Automated Acceptance Test Gate*, despliega en ambiente *Staging* con verificación *Smoke Check* y mantiene un mecanismo de *Rollback* automático ante fallos.
