# Informes de pruebas — Problema 1 (Aparcamiento)

- **Paso 3 (implementación de las pruebas):** Pareja 3 — Diego y Ángel.
- **Diseño de los casos (paso 2):** Pareja 2 — Pablo Menchén y Pablo Santillana: [`ISO2-2026-GrupoC05-Testing-P1.pdf`](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/blob/develop/docs/ISO2-2026-GrupoC05-Testing-P1.pdf).
- **Rama de pruebas:** `hotfix/paso3-pruebas`, creada desde `main`. Sube la versión del `pom.xml` a `1.0.1` y se integra en `main` (PR [#6](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/pull/6)) y en `develop` (PR [#7](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/pull/7)), como en git flow.
- **Ejecución de este informe:** `mvn clean verify site` el 13/12/2026 a las 20:00, sobre el commit [`8256c8c`](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/commit/8256c8c628588b2e3d850a1845fd748134a1fa83) de la rama `hotfix/paso3-pruebas` (JDK 25, Maven 3.9.16).
- **Integración continua:** GitHub Actions (`mvn -B verify`, JDK 21) termina en ✅ *success* en la rama y en los dos PR.

---

## 1. Resumen

| | Resultado |
|---|---|
| Pruebas ejecutadas (Surefire) | **128** |
| Fallos / errores / omitidas | **0 / 0 / 0** |
| Cobertura de instrucciones (JaCoCo) | **100 %** (404/404) |
| Cobertura de ramas | **100 %** (20/20) |
| Cobertura de líneas | **100 %** (116/116) — mínimo exigido: 80 % |
| Cobertura de métodos | **100 %** (33/33) |

Los métodos críticos (`CalculadoraTarifaAparcamiento#calcularCoste` y el constructor de `Ticket`) tienen el 100 % de instrucciones, ramas y líneas.

## 2. Cómo reproducirlo

```bash
mvn clean verify        # ejecuta las pruebas y falla si la cobertura de líneas baja del 80 %
mvn clean verify site   # además genera los informes HTML
```

- Surefire: `target/surefire-reports/` (y `target/site/surefire.html` con `site`).
- JaCoCo: `target/site/jacoco/index.html` (y `target/site/jacoco/jacoco.csv`).
- La integración continua publica los dos informes como artefacto `informes` de cada ejecución.

## 3. Clases de prueba implementadas (JUnit 5)

Se han implementado **todos** los conjuntos del documento del paso 2 (apartados 5 a 9), cada caso con su identificador en el nombre de la prueba. Las pruebas están en `src/test/java/es/uclm/iso2/aparcamiento/`:

| Clase de prueba | Criterio / apartado del paso 2 | Casos |
|---|---|---:|
| `CalculadoraTarifaEachUseTest` | Apartado 6 — *Each Use*: EU-01 a EU-24 | 24 |
| `CalculadoraTarifaPairwiseTest` | Apartado 7.2 — *Pairwise* reformulado: EU-01 a EU-04 + PW-01 a PW-54 | 58 |
| `CalculadoraTarifaDecisionesTest` | Apartados 8 y 9.1 — Cobertura de decisiones y MC/DC mínimo: CD-01 a CD-06 | 6 |
| `CalculadoraTarifaMcdcTest` | Apartado 9.2 — MC/DC reforzado con valores límite: MC-01 a MC-12 | 12 |
| `TicketTest` | Apartado 2 — Unidad de prueba `Ticket`: getters, truncado de segundos y excepciones | 5 |
| `AplicacionAparcamientoTest` | Apartado 8.3 — Decisiones de la consola A1, A2, A3 y bloques `catch` | 9 |
| `ConversorFechasTest` | Pruebas complementarias: conversión texto ⇄ fecha y formatos inválidos | 10 |
| `ConsolaTest` | Pruebas complementarias: `LectorTeclado` (fin de entrada y error de lectura) y `EscritorPantalla` | 3 |
| `MainTest` | Pruebas complementarias: arranque con `System.in`/`System.out` simulados | 1 |
| **Total** | | **128** |

En los casos válidos de Each Use y pairwise, además del coste se comprueba que `Ticket.getMinutosEstancia()` da los minutos que indica el documento, para verificar que la fecha de salida de cada fila es la correcta. Los casos con valores inválidos están en la clase auxiliar `CasosInvalidos` y se reutilizan en los cuatro conjuntos, igual que en el documento del paso 2.

## 4. Resultados de ejecución (Maven Surefire)

Comando ejecutado: `mvn clean verify`

| Suite (`es.uclm.iso2.aparcamiento.*`) | Pruebas | Fallos | Errores | Omitidas |
|---|---:|---:|---:|---:|
| `dominio.CalculadoraTarifaEachUseTest` | 24 | 0 | 0 | 0 |
| `dominio.CalculadoraTarifaPairwiseTest` | 58 | 0 | 0 | 0 |
| `dominio.CalculadoraTarifaDecisionesTest` | 6 | 0 | 0 | 0 |
| `dominio.CalculadoraTarifaMcdcTest` | 12 | 0 | 0 | 0 |
| `dominio.TicketTest` | 5 | 0 | 0 | 0 |
| `aplicacion.AplicacionAparcamientoTest` | 9 | 0 | 0 | 0 |
| `presentacion.ConversorFechasTest` | 10 | 0 | 0 | 0 |
| `presentacion.ConsolaTest` | 3 | 0 | 0 | 0 |
| `MainTest` | 1 | 0 | 0 | 0 |
| **Total** | **128** | **0** | **0** | **0** |

**Resultado:** `BUILD SUCCESS` (100 % de pruebas superadas).

Captura de `target/site/surefire.html` (commit `8256c8c`, 13/12/2026):

![Informe de Surefire](https://raw.githubusercontent.com/wiki/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/images/surefire.png)

## 5. Resultados de cobertura (JaCoCo 0.8.14)

| Clase | Instrucciones | Ramas | Líneas | Complejidad | Métodos |
|---|---:|---:|---:|---:|---:|
| `CalculadoraTarifaAparcamiento` *(lógica crítica)* | 100 % (68/68) | 100 % (6/6) | 100 % (15/15) | 100 % (6/6) | 100 % (3/3) |
| `Ticket` *(validación)* | 100 % (46/46) | 100 % (6/6) | 100 % (13/13) | 100 % (7/7) | 100 % (4/4) |
| `FechaNulaException` | 100 % (11/11) | — | 100 % (4/4) | 100 % (2/2) | 100 % (2/2) |
| `SalidaAnteriorAEntradaException` | 100 % (20/20) | — | 100 % (6/6) | 100 % (3/3) | 100 % (3/3) |
| `TicketInvalidoException` | 100 % (4/4) | — | 100 % (2/2) | 100 % (1/1) | 100 % (1/1) |
| `AplicacionAparcamiento` | 100 % (132/132) | 100 % (6/6) | 100 % (37/37) | 100 % (8/8) | 100 % (5/5) |
| `ConversorFechas` | 100 % (24/24) | — | 100 % (7/7) | 100 % (4/4) | 100 % (4/4) |
| `LectorTeclado` | 100 % (33/33) | 100 % (2/2) | 100 % (10/10) | 100 % (3/3) | 100 % (2/2) |
| `EscritorPantalla` | 100 % (25/25) | — | 100 % (10/10) | 100 % (4/4) | 100 % (4/4) |
| `FormatoFechaInvalidoException` | 100 % (12/12) | — | 100 % (4/4) | 100 % (2/2) | 100 % (2/2) |
| `FinDeEntradaException` | 100 % (9/9) | — | 100 % (4/4) | 100 % (2/2) | 100 % (2/2) |
| `Main` | 100 % (20/20) | — | 100 % (4/4) | 100 % (1/1) | 100 % (1/1) |
| **Total del proyecto** | **100 %** (404/404) | **100 %** (20/20) | **100 %** (116/116) | **100 %** (43/43) | **100 %** (33/33) |

Captura de `target/site/jacoco/index.html` (commit `8256c8c`, 13/12/2026):

![Informe de JaCoCo](https://raw.githubusercontent.com/wiki/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/images/jacoco.png)

### Conclusiones de cobertura

- Se supera el umbral mínimo del **80 %** exigido en el enunciado: 100 % de líneas, ramas, instrucciones y métodos.
- Los métodos críticos que contienen la lógica de negocio (`calcularCoste` y el constructor de `Ticket`) tienen el 100 % de cobertura.
- La regla de JaCoCo tiene ahora `haltOnFailure=true`: el build falla si la cobertura de líneas baja del 80 %.

## 6. Decisiones tomadas en el paso 3

1. **Rama `hotfix/paso3-pruebas` desde `main`**, como pide el enunciado. Como en git flow, el hotfix sube la versión (de `0.1.0-SNAPSHOT` a `1.0.1`, porque la versión publicada en `main` es la 1.0.0) y se integra en `main` y en `develop`.
2. **Pruebas parametrizadas** (`@ParameterizedTest` + `@CsvSource`): cada fila de la tabla del paso 2 es una línea del CSV, así se puede comparar directamente con el PDF.
3. **Se han programado todos los conjuntos**, no solo los recomendados (EU y MC). El coste es bajo con pruebas parametrizadas, y así queda comprobado también el pairwise.
4. **Mensajes de las excepciones:** en los casos inválidos, además del tipo de excepción y de `getCampo()`, se comprueba el mensaje con `assertEquals(..., e.getMessage())`, copiando el texto de `FechaNulaException` y `SalidaAnteriorAEntradaException`.
5. **Consola con dobles de prueba:** `AplicacionAparcamiento` se prueba con implementaciones falsas de `EntradaDatos` y `SalidaDatos` y un `Clock.fixed(...)`, sin teclado ni reloj real.
6. **JaCoCo 0.8.12 → 0.8.14:** la 0.8.12 no reconoce las clases de JDK 24 o 25 y llena el log de avisos si se ejecuta con un JDK reciente. El proyecto sigue compilando para Java 21.

## 7. Comprobación de que las pruebas detectan errores

Se han introducido a mano cuatro errores en el código, de uno en uno, y se ha ejecutado `mvn test`:

| Cambio introducido | ¿Lo detectan las pruebas? |
|---|---|
| `diasCompletos == 0` → `diasCompletos <= 1` | ✅ Fallan 19 casos (EU-17…EU-20, MC-09…MC-12, PW…) |
| `compareTo(TOPE_DIARIO) > 0` → `> 1` | ✅ Fallan 19 casos (EU-15, EU-16, MC-07, MC-08…) |
| `salida.isBefore(entrada)` → `salida.isBefore(entrada.minusMinutes(1))` | ✅ Fallan los casos de salida anterior |
| `minutos <= MINUTOS_GRATIS` → `minutos < MINUTOS_GRATIS` | ➖ No cambia ningún resultado: con 30 min se restan 30 − 30 = 0 minutos de pago y el coste sigue siendo 0,00 €. Es un *mutante equivalente*, no una carencia de las pruebas. |

Esto matiza el apartado 9.2 del paso 2: el par MC-05/MC-06 detecta un error en la frontera 30/31 que cambie el importe, pero el cambio de `<=` por `<` en esa condición no altera ningún resultado.
