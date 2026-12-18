# Actividades · semana del 14 al 18 de diciembre

Tres programas pequeños, uno cada día. Se siguen paso a paso en la web.

| Día | Tema | Apuntes | Actividad |
|---|---|---|---|
| Miércoles&nbsp;16 | [1. Depurar y documentar](#1-miércoles-16--depurar-y-documentar) | [Depurar y documentar][ap-dep] | [A25][a25] |
| Jueves&nbsp;17 | [2. Lanzar excepciones](#2-jueves-17--lanzar-excepciones-y-aserciones) | [UD2, apartado 6][ap-exc] | [A24][a24] |
| Viernes&nbsp;18 | [3. Sobrecarga y recursividad](#3-viernes-18--sobrecarga-y-recursividad) | [UD3, apartados 4 y 5][ap-sob] | [A32][a32] |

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

Para practicar más: ejercicios [de depurar y documentar][a25-m], [de excepciones][a24-m] y [de sobrecarga y recursividad][a32-m].

## 4. Viernes 18 · Dos proyectos

Dos programas cortos con arrays. Se ejecutan desde la terminal, en esta carpeta: `java Rand10.java` y `java TheMentalist.java`.

### `Rand10`: los dígitos del 0 al 9, sin repetir

[`Rand10.java`](Rand10.java) llena un array de 10 posiciones con los dígitos del 0 al 9 en orden aleatorio, sin repetir ninguno. Sale:

```
[4, 2, 8, 0, 9, 5, 6, 7, 3, 1]
```

| Código | Qué hace |
|---|---|
| `r10[pos] = -1` | Rellena el array con −1, que no es un dígito. Un array de `int` empieza lleno de 0: el 0 ya estaría «dentro» y nunca se podría guardar |
| `new Random(2627)` | La semilla: los números al azar salen siempre en el mismo orden, y el resultado es siempre el mismo |
| `while (existe)` | Saca un número al azar hasta dar con uno que no esté en el array |
| `for (int n : r10)` y `break` | Busca el número en el array y deja de buscar al encontrarlo |

### `TheMentalist`: adivinar el número pensado

[`TheMentalist.java`](TheMentalist.java) es la versión por consola de [The Mentalist](https://mrpiay.github.io/TheMentalist/). Se piensa un número del 0 al 63, el programa enseña seis tarjetas y pregunta en cuáles aparece. Con las respuestas, dice el número.

Cada número del 0 al 63 es una suma de potencias de 2 distintas: 1, 2, 4, 8, 16 y 32. La tarjeta 1 tiene los números que llevan el 1 en su suma; la tarjeta 2, los que llevan el 2; y así hasta la 6, con el 32. Cada tarjeta empieza por su potencia de 2: sumando el primer número de las tarjetas en las que aparece, sale el número pensado. Por ejemplo, 42 = 32 + 8 + 2, y aparece en las tarjetas 2, 4 y 6.

| Código | Qué hace |
|---|---|
| `int[][] tarjetas` | Las seis tarjetas, en un array de arrays: `tarjetas[i]` es la tarjeta `i + 1` |
| `ArrayList<Integer> numeros` y `Collections.shuffle(numeros)` | Copia la tarjeta en una lista y la mezcla, para que el orden no dé pistas |
| `printf("%3d ", …)` y `(j + 1) % 8 == 0` | Escribe cada número en 3 espacios y salta de línea cada 8: cuatro filas de ocho |
| `while (!respuesta.equalsIgnoreCase("S") && …)` | Repite la pregunta hasta que la respuesta es S o N, en mayúscula o en minúscula |
| `resultado += tarjetas[i][0]` | Si el número aparece, suma el primero de la tarjeta, su potencia de 2 |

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
