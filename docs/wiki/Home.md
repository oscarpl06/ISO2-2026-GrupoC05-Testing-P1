# ISO2-2026-GrupoC05-Testing-P1 — Aparcamiento

Problema 1 (ET.02.02): calcular el coste de una estancia en un aparcamiento a partir de la fecha/hora de entrada y la de salida.

- Los 30 primeros minutos son gratis; después se cobran 0,05 € por minuto, con un máximo de 20 € al día.
- Si alguna fecha es nula o la salida es anterior a la entrada, se lanza una excepción.

## Reparto

| Paso | Qué | Quién |
|------|-----|-------|
| 1 | Implementación del programa | Óscar |
| 2 | Diseño de los casos de prueba (ejercicio teórico) | Los Pablos |
| 3 | Pruebas JUnit + Surefire + JaCoCo (rama `hotfix`) | Diego y Ángel |

## Enlaces

- [README](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1#readme): compilación, ejecución, clase y método que hay que probar, y decisiones de diseño.
- [Enunciado (PDF)](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/blob/main/docs/Enunciado_T2_ESP_2026-27v1.1.pdf)
- [Diseño de los casos de prueba (paso 2, PDF)](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/blob/develop/docs/ISO2-2026-GrupoC05-Testing-P1.pdf)
- [Informes de pruebas](Informes-de-pruebas)
- Versión publicada: `v1.0.0`

## Qué hay que probar

`es.uclm.iso2.aparcamiento.dominio.CalculadoraTarifaAparcamiento#calcularCoste(LocalDateTime entrada, LocalDateTime salida)`

## Diseño de los casos de prueba (paso 2)

Documento: [ISO2-2026-GrupoC05-Testing-P1.pdf](https://github.com/oscarpl06/ISO2-2026-GrupoC05-Testing-P1/blob/develop/docs/ISO2-2026-GrupoC05-Testing-P1.pdf) (Pablo Menchén y Pablo Santillana).

Contenido: pseudocódigo, unidades de prueba, variables, valores de prueba (clases de equivalencia, valores límite y conjetura de errores), número máximo de casos, Each Use, pairwise, cobertura de decisiones, MC/DC y comentario de resultados.

Para el paso 3 recomendamos programar los casos **Each Use (EU-01 a EU-24)** y el **conjunto MC/DC reforzado (MC-01 a MC-12)**: entre los dos cubren todas las ramas y todas las fronteras (30/31, 430/431, 1439/1440/1441 y 1840/1841).
