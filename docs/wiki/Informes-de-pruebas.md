# Informes de pruebas

**Paso 3 (implementación de las pruebas):** Diego y Ángel (pareja 3).
**Diseño de los casos (paso 2):** Pablo Menchén y Pablo Santillana — [`ISO2-2026-GrupoC05-Testing-P1.pdf`](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/blob/develop/docs/ISO2-2026-GrupoC05-Testing-P1.pdf).
**Rama:** `hotfix/paso3-pruebas`, creada desde `main` (v1.0.0). Sube la versión del `pom.xml` a `1.0.1` y se integra en `main` y en `develop` mediante pull request (git flow).
**Integración continua:** la ejecución de GitHub Actions (`mvn -B verify`, JDK 21) sobre la rama `hotfix/paso3-pruebas` termina en ✅ *success*.

## Resumen

| | Resultado |
|---|---|
| Pruebas ejecutadas (Surefire) | **128** |
| Fallos / errores / omitidas | **0 / 0 / 0** |
| Cobertura de líneas (JaCoCo) | **100 %** (116/116) — mínimo exigido: 80 % |
| Cobertura de ramas | **100 %** (20/20) |
| Cobertura de instrucciones | **100 %** (404/404) |
| Cobertura de métodos | **100 %** (33/33) |

El método crítico, `CalculadoraTarifaAparcamiento#calcularCoste`, y la clase `Ticket` tienen el 100 % de líneas y ramas.

## Cómo reproducirlo

```bash
mvn clean verify        # ejecuta las pruebas y falla si la cobertura de líneas baja del 80 %
mvn clean verify site   # además genera los informes HTML
```

- Surefire: `target/surefire-reports/` (y `target/site/surefire-report.html` con `site`).
- JaCoCo: `target/site/jacoco/index.html`.
- La integración continua (GitHub Actions, JDK 21) ejecuta `mvn -B verify` y publica los dos informes como artefacto `informes`.

## Qué casos del paso 2 se han programado

Se han implementado **todos** los conjuntos del documento del paso 2 (apartados 5 a 9), cada caso con su identificador en el nombre de la prueba:

| Clase de prueba | Conjunto del paso 2 | Casos | Resultado |
|---|---|---|---|
| `CalculadoraTarifaEachUseTest` | Each Use (apartado 6): EU-01 a EU-24 | 24 | ✅ 24/24 |
| `CalculadoraTarifaPairwiseTest` | Pairwise reformulado (apartado 7.2): EU-01 a EU-04 + PW-01 a PW-54 | 58 | ✅ 58/58 |
| `CalculadoraTarifaDecisionesTest` | Cobertura de decisiones y MC/DC mínimo (apartados 8 y 9.1): CD-01 a CD-06 | 6 | ✅ 6/6 |
| `CalculadoraTarifaMcdcTest` | MC/DC reforzado con valores límite (apartado 9.2): MC-01 a MC-12 | 12 | ✅ 12/12 |
| `TicketTest` | Unidad de prueba `Ticket` (apartado 2): getters, truncado de segundos y excepciones | 5 | ✅ 5/5 |
| `AplicacionAparcamientoTest` | Decisiones de la consola A1, A2, A3 y bloques `catch` (apartado 8.3) | 9 | ✅ 9/9 |
| `ConversorFechasTest` | Conversión texto ⇄ fecha y formatos inválidos | 10 | ✅ 10/10 |
| `ConsolaTest` | `LectorTeclado` (fin de entrada y error de lectura) y `EscritorPantalla` | 3 | ✅ 3/3 |
| `MainTest` | Arranque de la aplicación con `System.in`/`System.out` simulados | 1 | ✅ 1/1 |
| **Total** | | **128** | ✅ **128/128** |

En los casos válidos de Each Use y pairwise, además del coste se comprueba que `Ticket.getMinutosEstancia()` da los minutos que indica el documento, para verificar que la fecha de salida de cada fila es la correcta.

Los casos con valores inválidos (entrada `null`, salida `null` y salida anterior) están en la clase auxiliar `CasosInvalidos` y se reutilizan en los cuatro conjuntos, igual que en el documento del paso 2. También se comprueba el campo de `FechaNulaException` y las fechas guardadas en `SalidaAnteriorAEntradaException`.

## Decisiones tomadas en el paso 3

1. **Rama `hotfix/paso3-pruebas` desde `main`**, como pide el enunciado y siguiendo la convención `hotfix/…` del README. Como en git flow, el hotfix sube la versión (de `0.1.0-SNAPSHOT` a `1.0.1`, porque la versión publicada en `main` es la 1.0.0) y se integra en `main` y en `develop`.
2. **Pruebas parametrizadas** (`@ParameterizedTest` + `@CsvSource`): cada fila de la tabla del paso 2 es una línea del CSV, así se puede comparar directamente con el PDF.
3. **Se han programado todos los conjuntos**, no solo los recomendados (EU y MC). El coste es bajo con pruebas parametrizadas, y así queda comprobado también el pairwise.
4. **Consola con dobles de prueba:** `AplicacionAparcamiento` se prueba con implementaciones falsas de `EntradaDatos` y `SalidaDatos` y un `Clock.fixed(...)`, sin teclado ni reloj real.
5. **`haltOnFailure=true`** en la regla de JaCoCo: a partir de ahora el build falla si la cobertura de líneas baja del 80 %.
6. **JaCoCo 0.8.12 → 0.8.14:** la 0.8.12 no reconoce las clases de JDK 24 o 25 y llena el log de avisos si se ejecuta con un JDK reciente. El proyecto sigue compilando para Java 21.

## Comprobación de que las pruebas detectan errores

Se han introducido a mano cuatro errores en el código, de uno en uno, y se ha ejecutado `mvn test`:

| Cambio introducido | ¿Lo detectan las pruebas? |
|---|---|
| `diasCompletos == 0` → `diasCompletos <= 1` | ✅ Fallan 19 casos (EU-17…EU-20, MC-09…MC-12, PW…) |
| `compareTo(TOPE_DIARIO) > 0` → `> 1` | ✅ Fallan 19 casos (EU-15, EU-16, MC-07, MC-08…) |
| `salida.isBefore(entrada)` → `salida.isBefore(entrada.minusMinutes(1))` | ✅ Fallan los casos de salida anterior |
| `minutos <= MINUTOS_GRATIS` → `minutos < MINUTOS_GRATIS` | ➖ No cambia ningún resultado: con 30 min se restan 30 − 30 = 0 minutos de pago y el coste sigue siendo 0,00 €. Es un *mutante equivalente*, no una carencia de las pruebas. |

Esto matiza el apartado 9.2 del paso 2: el par MC-05/MC-06 detecta un error en la frontera 30/31 que cambie el importe, pero el cambio de `<=` por `<` en esa condición no altera ningún resultado.
