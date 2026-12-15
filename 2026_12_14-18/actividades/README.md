# Actividades · semana del 14 al 18 de diciembre

Tres temas de la UD2 y la UD3 que completan la 1ª evaluación: depurar y documentar, lanzar excepciones, y sobrecarga y recursividad. Entran en la 2ª evaluación.

Las clases se siguen con la [web del módulo](https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/). Cada día tiene su tema, sus apuntes y un programa pequeño que se crea desde cero:

| Día | Tema | Apuntes | Actividad |
|---|---|---|---|
| Miércoles 16 | [1. Depurar y documentar](#1-miércoles-16--depurar-y-documentar) | [Depurar y documentar][ap-dep] | [A25 · `media-hasta-n`][a25] |
| Jueves 17 | [2. Lanzar excepciones](#2-jueves-17--lanzar-excepciones-y-aserciones) | [UD2, apartado 6][ap-exc] | [A24 · `calificacion`][a24] |
| Viernes 18 | [3. Sobrecarga y recursividad](#3-viernes-18--sobrecarga-y-recursividad) | [UD3, apartados 4 y 5][ap-sob] | [A32 · `calculos`][a32] |

La web abarca el módulo entero; para esta semana bastan las páginas de la tabla. Esta semana no hay cuestionario ni entrega en Teams.

## Cómo se trabaja cada día

1. Leer el apartado de los apuntes.
2. Seguir la actividad paso a paso, en la terminal de Ubuntu y VS Code. Los proyectos se crean en `~/dam/prog`, como indica la web, y no en `~/dam2627/prog`, la carpeta de las semanas anteriores.
3. Al final de cada paso, comprobar que sale lo que pone en «Comprueba que…» antes de pasar al siguiente. Si no sale, mirar la tabla «Si algo falla» de la actividad.
4. Terminar con «Hazlo tú»: un cambio pequeño, sin copiar, con la solución en el desplegable.

## 1. Miércoles 16 · Depurar y documentar

Un programa con dos fallos: compila y se ejecuta, pero da mal la media. Se encuentran con el depurador, mirando cuánto vale cada variable, y después se documenta.

| Sesión | Qué se hace |
|---|---|
| 13:00 | Apuntes: [depurar con el depurador][ap-dep1]. Actividad: [paso 1, crear el proyecto y ver que falla][a25-1], y [paso 2, instalar el depurador][a25-2] |
| 13:50 | [Paso 3, punto de ruptura y paso a paso][a25-3], y [paso 4, expresiones en Watch][a25-4] |
| 14:40 | Apuntes: [comentar y documentar][ap-dep2]. Actividad: [paso 5, Javadoc][a25-5], y [Hazlo tú][a25-h] |

**Al terminar se sabe:** parar un programa en una línea, seguirlo paso a paso para encontrar un fallo, y documentar una clase con Javadoc.

## 2. Jueves 17 · Lanzar excepciones y aserciones

Un programa que convierte una nota en su calificación. Hasta ahora se recogían las excepciones de Java con `try-catch`; ahora se crea una propia y se lanza.

| Sesión | Qué se hace |
|---|---|
| 12:10 | Apuntes: [lanzar y crear excepciones; aserciones][ap-exc]. Actividad: [paso 1, crear el proyecto y ver qué falla][a24-1], y [paso 2, crear una excepción propia y lanzarla][a24-2] |
| 13:00 | [Paso 3, varios `catch`][a24-3], y [paso 4, una aserción][a24-4] |
| 13:50 | [Paso 5, la aserción detecta un error][a24-5], y [Hazlo tú][a24-h] |

**Al terminar se sabe:** lanzar una excepción con `throw`, recoger cada error con su `catch`, y qué diferencia hay entre una excepción y una aserción.

## 3. Viernes 18 · Sobrecarga y recursividad

Varios cálculos pequeños: el mayor de varios números, el factorial y la suma de las cifras.

| Sesión | Qué se hace |
|---|---|
| 10:10 | Apuntes: [sobrecarga y recursividad][ap-sob]. Actividad: [paso 1, crear el proyecto][a32-1], y [paso 2, sobrecarga][a32-2] |
| 11:00 | Actividad: [paso 3, el factorial][a32-3], y [paso 4, la suma de las cifras][a32-4] |
| 12:10 | Apuntes: [cómo se ejecuta una función recursiva][ap-rec]. Actividad: [paso 5, la traza][a32-5], [paso 6, sin caso base][a32-6], y [Hazlo tú][a32-h] |

**Al terminar se sabe:** qué método elige Java cuando varios tienen el mismo nombre, y seguir las llamadas de un método recursivo hasta su caso base.

## Para estudiar

De cada tema, por orden:

1. Releer sus apuntes en la web.
2. Pasar la «Lista final de comprobaciones» de la actividad con el programa propio.
3. Explicar con palabras propias cada punto de «Al terminar se sabe», con el programa delante.
4. Hacer los ejercicios de «Más práctica», al final de la actividad, primero sin mirar la solución: [de depurar y documentar][a25-m], [de excepciones][a24-m], y [de sobrecarga y recursividad][a32-m].

[ap-dep]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/apuntes-depurar-y-documentar/
[ap-dep1]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/apuntes-depurar-y-documentar/#1-depurar-con-el-depurador
[ap-dep2]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/apuntes-depurar-y-documentar/#2-comentar-y-documentar-javadoc
[ap-exc]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/apuntes/#6-lanzar-y-crear-excepciones-aserciones
[ap-sob]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/apuntes/#4-sobrecarga-y-recursividad
[ap-rec]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/apuntes/#5-cómo-se-ejecuta-una-función-recursiva
[a25]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/
[a25-1]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#paso-1--crear-el-proyecto-y-ver-que-falla
[a25-2]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#paso-2--instalar-el-depurador
[a25-3]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#paso-3--punto-de-ruptura-y-paso-a-paso
[a25-4]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#paso-4--expresiones-en-watch
[a25-5]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#paso-5--comentar-y-documentar-javadoc
[a25-h]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#hazlo-tú
[a25-m]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A25-depurar-y-documentar/#más-práctica
[a24]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/
[a24-1]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#paso-1--crear-el-proyecto-y-ver-qué-falla
[a24-2]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#paso-2--crear-una-excepción-propia-y-lanzarla-con-throw
[a24-3]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#paso-3--varios-catch-cada-error-con-su-aviso
[a24-4]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#paso-4--una-aserción-lo-que-el-programa-da-por-supuesto
[a24-5]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#paso-5--la-aserción-detecta-un-error
[a24-h]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#hazlo-tú
[a24-m]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD2-control-de-flujo-y-excepciones/actividades/A24-lanzar-y-crear-excepciones/#más-práctica
[a32]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/
[a32-1]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#paso-1--crear-el-proyecto
[a32-2]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#paso-2--sobrecarga-el-mayor-de-varios-números
[a32-3]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#paso-3--recursividad-el-factorial
[a32-4]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#paso-4--la-suma-de-las-cifras
[a32-5]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#paso-5--ver-las-llamadas-la-traza
[a32-6]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#paso-6--sin-caso-base-stackoverflowerror
[a32-h]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#hazlo-tú
[a32-m]: https://mrpiay.github.io/FPDAM/PROG/1a-evaluacion/UD3-funciones/actividades/A32-sobrecarga-y-recursividad/#más-práctica
