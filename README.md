# ISO2-2026-GrupoC05-Testing-P1

[![Maven CI](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/actions/workflows/maven.yml/badge.svg?branch=develop)](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/actions/workflows/maven.yml)

Problema 1 (ET.02.02) del segundo trabajo de Ingeniería del Software II (curso 2026-27):
**coste de la estancia en un aparcamiento**.

- Enunciado: [`docs/Enunciado_T2_ESP_2026-27v1.1.pdf`](docs/Enunciado_T2_ESP_2026-27v1.1.pdf)
- Diseño de los casos de prueba (paso 2): [`ISO2-2026-GrupoC05-Testing-P1.pdf`](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/wiki/ISO2-2026-GrupoC05-Testing-P1.pdf) (en la wiki)
- Wiki del proyecto (informes de pruebas): [Wiki](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/wiki)

## Reparto de trabajo

| Paso | Qué | Quién |
|------|-----|-------|
| 1 | Implementación del programa (este código) | **Óscar** |
| 2 | Diseño de los casos de prueba (ejercicio teórico) | Pablo M. y Pablo S. |
| 3 | Implementación de las pruebas en JUnit, Surefire y JaCoCo (rama `hotfix`) | Diego y Ángel |

## Ramas

- `main`: versiones publicadas. Tiene la versión del paso 1 y pasa a `1.0.1` con el hotfix del paso 3 (etiqueta `v1.0.1`, creada al fusionar el PR #6).
- `develop`: integración del código.
- `feature/…`: cada cambio se hace en una rama `feature/…` y entra en `develop` mediante pull request.
- `hotfix/…`: la usa la pareja del paso 3 para añadir las pruebas. `hotfix/paso3-pruebas` sale de `main`, sube la versión a `1.0.1` y se integra en `main` y en `develop` mediante pull request (git flow).

## Cómo se compila y se ejecuta

Requisitos: JDK 21 y Maven 3.9 o superior.

```bash
mvn clean verify
```

```bash
java -jar target/ISO2-2026-GrupoC05-Testing-P1-*.jar
```

Informes (Surefire, JaCoCo e información del proyecto) en `target/site/index.html`:

```bash
mvn clean verify site
```

Ejemplo de sesión:

```text
=== Calculadora de tarifas del aparcamiento ===
Formato de fecha/hora: dd/MM/aaaa HH:mm. Escriba 'salir' para terminar.
Fecha/hora de entrada: 01/12/2026 10:00
Fecha/hora de salida (vacío = ahora): 01/12/2026 10:31
Coste de la estancia: 0,05 €
Fecha/hora de entrada: salir
Hasta pronto.
```

## Qué hay que probar

**Clase:** `es.uclm.iso2.aparcamiento.dominio.CalculadoraTarifaAparcamiento`
**Método:** `BigDecimal calcularCoste(LocalDateTime entrada, LocalDateTime salida) throws TicketInvalidoException`

Devuelve el coste en euros con dos decimales. Este método crea un `Ticket`, cuyo constructor hace las validaciones:

| Situación | Resultado |
|-----------|-----------|
| `entrada == null` | `FechaNulaException` (`getCampo()` = `"entrada"`) |
| `salida == null` | `FechaNulaException` (`getCampo()` = `"salida"`) |
| `salida` anterior a `entrada` | `SalidaAnteriorAEntradaException` |
| Estancia válida | coste ≥ 0,00 € |

Las tres excepciones heredan de `TicketInvalidoException` (comprobada).

Las constantes de la tarifa son públicas para usarlas en las pruebas:
`MINUTOS_GRATIS = 30`, `MINUTOS_POR_DIA = 1440`, `PRECIO_MINUTO = 0.05`, `TOPE_DIARIO = 20.00`.

Algunos valores de referencia:

| Estancia | Coste |
|----------|-------|
| 0 min | 0,00 € |
| 30 min | 0,00 € |
| 31 min | 0,05 € |
| 429 min (7 h 9 min) | 19,95 € |
| 430 min (7 h 10 min) | 20,00 € (se alcanza el tope) |
| 1439 min | 20,00 € |
| 1440 min (24 h) | 20,00 € |
| 1441 min | 20,05 € |
| 1470 min (24 h 30 min) | 21,50 € |
| 2 días + 7 h 10 min | 60,00 € |

### Estructura

```
es.uclm.iso2.aparcamiento
├── Main                                  monta las piezas y arranca
├── dominio                               lógica de negocio (no conoce la consola)
│   ├── Ticket                            entrada/salida validadas en el constructor (private final)
│   ├── CalculadoraTarifa                 interfaz
│   ├── CalculadoraTarifaAparcamiento     ← método a probar
│   └── excepciones
│       ├── TicketInvalidoException       base (checked)
│       ├── FechaNulaException
│       └── SalidaAnteriorAEntradaException
├── presentacion                          consola
│   ├── EntradaDatos / LectorTeclado      leer de teclado
│   ├── SalidaDatos / EscritorPantalla    escribir en pantalla
│   ├── ConversorFechas                   texto ⇄ LocalDateTime
│   ├── FormatoFechaInvalidoException
│   └── FinDeEntradaException
└── aplicacion
    └── AplicacionAparcamiento            bucle de consola; recibe un Clock inyectado
```

Principios SOLID aplicados:

- **Responsabilidad única:** el ticket valida, la calculadora calcula, la consola lee y escribe, y `Main` solo monta las piezas.
- **Abierto/cerrado y Liskov:** para otra tarifa basta con otra implementación de `CalculadoraTarifa`.
- **Segregación de interfaces:** las interfaces de entrada y de salida están separadas.
- **Inversión de dependencias:** `AplicacionAparcamiento` depende de interfaces. Se le pueden pasar dobles de prueba y un `Clock.fixed(...)`.

El dominio no usa `LocalDateTime.now()`. La hora actual solo se usa en la consola, cuando la salida se deja vacía, y se obtiene del `Clock` inyectado.

## Decisiones

Dudas del enunciado y decisión tomada:

1. **Validaciones en el constructor.** El enunciado propone valorarlo y se ha hecho así: `Ticket` valida en el constructor y sus atributos son `private final`, así que no puede existir un ticket inválido. El método `calcularCoste` recibe las dos fechas, como pide el enunciado, y construye el `Ticket` internamente.
2. **Excepciones propias y comprobadas.** Hay una para cada situación (fecha nula / salida anterior) y una base común, `TicketInvalidoException`. Son *checked* para obligar a tratarlas. En la consola, también se usan excepciones para controlar el flujo: formato de fecha incorrecto y fin de la entrada.
3. **Entrada igual a salida:** es válida y cuesta 0,00 €, porque la salida no es *anterior* a la entrada.
4. **Granularidad:** se cobran **minutos completos**; los segundos sobrantes se descartan. La consola trabaja en minutos (`HH:mm`), así que los segundos solo aparecen si se llama al método directamente.
5. **Minutos gratis:** los 30 primeros minutos **de la estancia** son gratis, una sola vez, no cada día. Una estancia de 30 min exactos cuesta 0 €; a partir del minuto 31 se cobran los minutos que pasan de 30 (31 min → 1 min de pago → 0,05 €).
6. **Tope «diario»:** se interpreta como un máximo de 20 € por cada **bloque de 24 horas contado desde la entrada**, no por día natural. Así el precio no depende de la hora del día a la que se entra. Cálculo:
   - cada día completo (1440 min) cuesta 20 €. Con 0,05 €/min, 1410 minutos de pago serían 70,50 €, que ya supera el tope;
   - los minutos que sobran del último día se cobran a 0,05 €/min, con un máximo de 20 €. Si la estancia no llega a un día, primero se restan los 30 minutos gratis;
   - por ejemplo, 24 h 30 min = 20 € + 30 min × 0,05 € = 21,50 €.
7. **Importes:** se usa `BigDecimal` con 2 decimales y redondeo `HALF_UP`, para evitar los errores de redondeo de `double`.
8. **Zona horaria / cambios de hora:** se usa `LocalDateTime` (hora local del ticket) y no se tienen en cuenta los cambios de horario de verano.
9. **Formato en consola:** `dd/MM/aaaa HH:mm`, con validación estricta (p. ej., `31/02/2026` se rechaza). Si la salida se deja vacía, se toma la hora actual del `Clock` inyectado. `salir` termina la aplicación.
10. **Pruebas:** el paso 1 no incluía pruebas (las diseñan y programan otras parejas). En el paso 3 (rama `hotfix/paso3-pruebas`) se han añadido las pruebas JUnit y la regla de JaCoCo del 80 % de líneas está con `haltOnFailure=true`. Resultados en la página [Informes de pruebas](docs/wiki/Informes-de-pruebas.md).
