# Programación · 1º DAM · Examen parcial (P2) · Simulacro

- **Duración del examen:** 2 horas y 30 minutos, en tres sesiones de 50 minutos. El examen tiene 45 preguntas y 15 adicionales; este simulacro tiene más, 72 y 24, para practicar con todas.
- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares. Conviene contestar aunque haya dudas: compensa en cuanto se acierta más de una de cada tres veces.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.
- En total, 72 preguntas y 72 puntos; la nota, de 0 a 10, es proporcional: puntos obtenidos × 10 / 72.
- **Preguntas adicionales:** al final hay 24 preguntas optativas, con las mismas reglas, para sustituir preguntas del examen que no se sepan. Sus puntos se suman a los demás, pero la nota no pasa de 72 puntos, es decir, de un 10.
- Las preguntas van agrupadas por unidad didáctica (UD) y tema. Las de código son fragmentos cortos de Java que se leen; no hay que escribir nada. Los fragmentos que usan `Arrays`, `Pattern` o `Matcher` llevan sus `import`, aunque no se muestren.
- Debajo de cada pregunta, la respuesta correcta marcada y su porqué.

---

## UD1 · Fundamentos de Java

### Tipos, variables, constantes, operadores, comentarios, programas simples y consola

**1.** `7 / 2` da `3` y `7 % 2` da `1`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Entre enteros, `/` es una **división entera**: se pierden los decimales. `%` da el **resto**: 7 = 2 × 3 + 1.

**2.** Une cada línea con lo que imprime.

| | Línea | | Qué imprime |
|---|---|---|---|
| 1 | `System.out.println("Tienes " + 20 + 1);` | a | `21 años` |
| 2 | `System.out.println("Tienes " + (20 + 1));` | b | `131` |
| 3 | `System.out.println(20 + 1 + " años");` | c | `Tienes 201` |
| 4 | `System.out.println('A' + 'B');` | d | `AB` |
| | | e | `Tienes 21` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **e** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `+` se calcula de izquierda a derecha: en cuanto hay un `String`, lo que viene después se **une** como texto (`"Tienes " + 20` ya es un texto, y se le une el `1`). Con paréntesis, primero se **suma** `20 + 1`; y en `20 + 1 + " años"`, la suma va antes que el texto. Un `char` es, por dentro, un número, su código: `'A' + 'B'` suma 65 + 66 = 131. La d sería `"" + 'A' + 'B'`.

**3.** Este fragmento imprime `136`.

```java
String nombre = "Ana García";
System.out.println("" + nombre.charAt(0) + nombre.charAt(4));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`AG`**: `""` va primero, así que todo se une como texto. Las posiciones empiezan en 0: la `A` está en la 0 y la `G`, en la 4. Saldría `136` con `"" + (nombre.charAt(0) + nombre.charAt(4))`: los paréntesis hacen que primero se sumen los códigos de los dos `char`, 65 + 71.

**4.** `String` es un tipo primitivo, como `int`, `double`, `char` y `boolean`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `String` es una **clase**: un texto, entre comillas dobles, con sus métodos (`length`, `trim`…). Los primitivos son los enteros, los decimales, `char` y `boolean`.

**5.** Después de `final int MAXIMO = 100;`, la línea `MAXIMO = 200;` no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `final` la convierte en **constante**, que no cambia: `javac` da `cannot assign a value to final variable MAXIMO`. Por convenio, las constantes van en mayúsculas.

**6.** El contenido de dos `String` se compara con `equals`, no con `==`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `==` compara si son el **mismo objeto**, no su contenido. Para no distinguir mayúsculas, `equalsIgnoreCase`.

**7.** `System.out.print("Hola")` escribe `Hola` y salta de línea.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `print` escribe sin saltar de línea; **`println`** escribe y salta.

**8.** Une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `Math.sqrt(16)` | a | `12` |
| 2 | `Math.max(7, 12)` | b | `4` |
| 3 | `Math.pow(2, 10)` | c | `4.0` |
| 4 | `"Ana García".indexOf("G")` | d | `1024` |
| | | e | `1024.0` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **e** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `Math.sqrt` y `Math.pow` devuelven siempre un `double`, aunque el resultado sea exacto: `4.0` y `1024.0`. `Math.max` con dos `int` devuelve un `int`. `indexOf` da la posición donde empieza el texto, contando desde 0. La d no sale de ninguna: `Math.pow` da `1024.0`.

### Estructura del programa, proyectos, entorno y compilación

**9.** `javac` traduce el código fuente (`.java`) a bytecode (`.class`), y `java` ejecuta ese bytecode en la JVM (máquina virtual de Java).

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El bytecode no depende del sistema operativo: por eso un programa Java funciona igual en Windows, Linux y macOS. `java` ejecuta los `.class`, no el código fuente: después de cambiar un `.java`, hay que volver a compilar.

**10.** En «Java 0», `Principal` está en el paquete `dam` y se compila con `javac -d bin src/dam/*.java`. Desde la carpeta del proyecto, se ejecuta con `java -cp bin Principal`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Sale `ClassNotFoundException: Principal`: falta el paquete. La clase se escribe con su **nombre completo**: `java -cp bin dam.Principal`.

**11.** En «Java 0», desde la carpeta `java-pr0`, une cada orden con lo que hace.

| | Orden | | Qué hace |
|---|---|---|---|
| 1 | `javac -d bin src/dam/*.java` | a | Lista lo que contiene el zip, sin extraer nada |
| 2 | `java -cp bin dam.Principal` | b | Compila las dos clases y deja los `.class` en `bin/dam/` |
| 3 | `zip -r $USER-pr0.zip src/ bin/` | c | Ejecuta el programa: busca `dam.Principal` en `bin/dam/Principal.class` |
| 4 | `unzip -l $USER-pr0.zip` | d | Crea un zip con `src` y `bin` y todo lo que contienen |
| | | e | Compila solo `Principal` y busca `Auxiliar` en `src/dam/` |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* `-d bin` es la carpeta de destino de los `.class`, con una carpeta por paquete; `-cp bin` dice dónde buscarlos. En `zip`, `-r` incluye las subcarpetas. La e la hace `javac -d bin -sourcepath src src/dam/Principal.java`.

**12.** Con `import static dam.Auxiliar.*;`, `Principal` llama a `print` y a `getInt` sin escribir `Auxiliar.` delante.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `import static` importa los miembros estáticos de la clase, y `.*` quiere decir todos. Necesita la forma `paquete.Clase`: por eso, en el paso 2 de «Java 0», `import static Auxiliar.*;` no compilaba, porque `Auxiliar` aún no estaba en ningún paquete.

### Conversiones de tipo y formatos de salida

**13.** Las dos últimas líneas de este fragmento imprimen `57.333333333333336`.

```java
int suma = 42 + 97 + 33;
System.out.println(suma / 3);
System.out.println((double) suma / 3);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La primera imprime **`57`**: `int / int` es una división entera. Solo la segunda imprime `57.333333333333336`, porque `(double)` convierte la suma en decimal **antes** de dividir. Con `String.format("%.2f", …)` saldría con dos decimales: `57.33` (o `57,33`, según el idioma del sistema).

## UD2 · Control de flujo y excepciones

### Selección y programas con varias estructuras de control

**14.** Este fragmento imprime solo `Uno`.

```java
int opcion = 1;
switch (opcion) {
    case 1:
        System.out.println("Uno");
    case 2:
        System.out.println("Dos");
        break;
    default:
        System.out.println("Otra");
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime `Uno` y `Dos`. Al `case 1` le falta el `break`, así que se ejecuta también el `case 2`, hasta su `break`.

**15.** En un `switch` con flechas (`case 1 -> …`) no hace falta `break`: cada caso ejecuta solo lo suyo.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es la forma de Java 14 en adelante: nunca sigue con el caso siguiente. Si un caso tiene varias instrucciones, van entre llaves.

**16.** Este fragmento imprime `Aprobado`.

```java
int nota = 50;
if (nota < 50) {
    System.out.println("Suspenso");
} else if (nota < 70) {
    System.out.println("Aprobado");
} else {
    System.out.println("Notable");
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `50 < 50` es falso, así que pasa al `else if`, y `50 < 70` es verdadero. En cuanto se cumple una condición, las demás ya no se miran.

**17.** Un `switch` sirve para comprobar un rango, como `edad < 18 || edad > 65`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Los rangos y las condiciones con varias variables se comprueban con **`if`**. El `switch` compara un valor con una lista de valores concretos, como las opciones de un menú.

**18.** En «CSV notas», el menú es un `do-while` con un `switch` dentro: se muestra al menos una vez y se repite mientras la opción no sea 0.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `do-while` comprueba la condición al final, `while (opcion != 0)`, así que el menú sale al menos una vez. Cada `case` llama al método de su opción.

**19.** En el menú de «CSV notas» terminado, une lo que se escribe con lo que sale.

| | Se escribe | | Sale |
|---|---|---|---|
| 1 | `9` | a | `No hay trimestre 5` |
| 2 | `0` | b | `Opción no válida`, y vuelve a salir el menú |
| 3 | `hola` | c | `Hasta luego`, y el programa termina |
| 4 | `3` y después `5` | d | `Eso no es un número. Prueba otra vez:` |
| | | e | El programa termina con `NumberFormatException` |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* El `default` recoge cualquier opción que no está en el menú, y el `case 0` despide y termina el bucle. `getInt` recoge la excepción con `try-catch` y vuelve a preguntar: la e pasaba antes del paso 8. La opción 3 comprueba `trimestre < 1 || trimestre > 3` antes de buscar.

### Bucles, saltos y control de excepciones

**20.** Un `do-while` comprueba la condición antes de cada vuelta, como un `while`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La comprueba **después**: por eso se ejecuta al menos una vez. El `while` y el `for` la comprueban antes.

**21.** Un `while` se ejecuta siempre al menos una vez.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Comprueba la condición **antes**: si es falsa desde el principio, no se ejecuta nunca. El que da al menos una vuelta es el `do-while`.

**22.** Este fragmento imprime `10`.

```java
int suma = 0;
for (int i = 1; i <= 4; i++) {
    suma += i;
}
System.out.println(suma);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `suma` es un **acumulador**: 1 + 2 + 3 + 4 = 10.

**23.** Este fragmento imprime `72`, `90` y `61`, cada uno en una línea.

```java
int[] notas = {72, 35, 90, 48, 100, 61};
for (int i = 0; i < notas.length; i++) {
    if (notas[i] < 50) {
        continue;
    }
    if (notas[i] == 100) {
        break;
    }
    System.out.println(notas[i]);
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime solo `72` y `90`. Con 35 y 48, `continue` se salta el resto de la vuelta. Al llegar al 100, `break` termina el bucle entero, y el 61, que va después, ya no se mira.

**24.** Une cada instrucción con lo que hace.

| | Instrucción | | Qué hace |
|---|---|---|---|
| 1 | `break` | a | Sale del método; si devuelve algo, con su valor |
| 2 | `continue` | b | Repite siempre: en `getInt`, solo se sale con el `break` |
| 3 | `return` | c | Termina el bucle (o el `switch`) en ese momento |
| 4 | `while (true)` | d | Pasa a la siguiente vuelta del bucle, sin hacer lo que queda de la actual |
| | | e | Vuelve a empezar el bucle desde la primera vuelta |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `break` no ejecuta ni lo que queda de esta vuelta ni las demás; `continue`, lo que queda de esta, y las demás sí. Ninguna instrucción vuelve a empezar el bucle desde la primera vuelta.

**25.** `Integer.parseInt("veinte")` lanza una `NumberFormatException`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `Integer.parseInt` solo convierte textos que son números, como `"20"`. Si nadie recoge la excepción, el programa termina con un mensaje de error.

**26.** Este fragmento imprime `No es un número` y después `Fin`.

```java
try {
    int n = Integer.parseInt("8a");
    System.out.println("Número: " + n);
} catch (NumberFormatException e) {
    System.out.println("No es un número");
}
System.out.println("Fin");
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `parseInt("8a")` lanza la excepción: el resto del `try` no se ejecuta, salta al `catch` y el programa sigue después, con `Fin`.

**27.** En este `getInt` de «CSV notas», si se escribe `hola`, se ejecuta el `break` y después el `catch`.

```java
public static int getInt() {
    int numero;
    while (true) {
        try {
            numero = Integer.parseInt(teclado.nextLine().trim());
            break;
        } catch (NumberFormatException e) {
            print("Eso no es un número. Prueba otra vez:");
        }
    }
    return numero;
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Si `parseInt` falla, el resto del `try` no se ejecuta, **tampoco el `break`**: salta al `catch`, que avisa, y el bucle vuelve a empezar.

**28.** `IOException` es una excepción comprobada: Java obliga a tratarla, y sin `try-catch` el programa no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Sale cuando falla la lectura de un archivo. `NumberFormatException`, en cambio, no obliga: el programa compila y la excepción aparece, si aparece, al ejecutarlo.

**29.** Une cada excepción con cuándo sale.

| | Excepción | | Cuándo sale |
|---|---|---|---|
| 1 | `NumberFormatException` | a | Se usa algo que vale `null` |
| 2 | `ArrayIndexOutOfBoundsException` | b | `Integer.parseInt` recibe un texto que no es un número |
| 3 | `NullPointerException` | c | Falla la lectura de un archivo |
| 4 | `IOException` | d | Se usa una posición fuera del array |
| | | e | Falta un `;` al final de una instrucción |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* Las cuatro son errores de **ejecución**. La e es un error de **compilación**: sale al compilar con `javac`, y el programa no llega a ejecutarse.

**30.** Este fragmento compila, pero al ejecutarse lanza una `ArrayIndexOutOfBoundsException`.

```java
int[] a = {1, 2, 3};
System.out.println(a[3]);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Las posiciones van de 0 a `length - 1`, de 0 a 2: la 3 no existe. `javac` no lo detecta; sale al ejecutar: `Index 3 out of bounds for length 3`.

**31.** Este fragmento imprime `4`.

```java
int n = 10;
int vueltas = 0;
while (n > 1) {
    n = n / 2;
    vueltas++;
}
System.out.println(vueltas);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`3`**. `n / 2` es una división entera: 10 → 5 → 2 → 1. Con `n = 1`, `1 > 1` es falso y el bucle termina, después de tres vueltas.

**32.** En este `getInt` de «CSV notas», si se escribe un número, el `while (true)` no termina nunca.

```java
public static int getInt() {
    int numero;
    while (true) {
        try {
            numero = Integer.parseInt(teclado.nextLine().trim());
            break;
        } catch (NumberFormatException e) {
            print("Eso no es un número. Prueba otra vez:");
        }
    }
    return numero;
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `while (true)` repite siempre, pero tiene una salida: si `parseInt` funciona, se guarda el número y el **`break`** sale del bucle. Después, `return numero` lo devuelve.

### Probar un programa

**33.** Un caso de prueba es una entrada y la salida que se espera: para un método que suma dos números, «2 y 3» → «5».

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Se prepara antes de probar, y se compara lo que sale con lo que debería salir.

**34.** Para probar `buscarPosNombre` de «CSV notas», basta con probar nombres que están en la lista.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Hay que probar los casos normales, los **límites** (el primero, el último) y los **erróneos**. En «CSV notas» se prueban también `nombre02`, en minúsculas, `  Nombre03 `, con espacios, y `Pepe`, que no está.

**35.** Al probar la opción 3 de «CSV notas», el mejor de un trimestre (del 1 al 3), une cada término con su ejemplo.

| | Término | | Ejemplo |
|---|---|---|---|
| 1 | Caso normal | a | `print("col = " + col);`, para ver cuánto vale una variable |
| 2 | Caso límite | b | El trimestre `5`, que no existe |
| 3 | Caso erróneo | c | El trimestre `2` |
| 4 | Mensaje de control | d | El trimestre `3`, el último |
| | | e | `javac -d bin src/dam/*.java` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Los límites son el primero y el último; los erróneos, lo que no debería aceptarse. Si sale algo distinto de lo esperado, un **mensaje de control** muestra cuánto vale una variable y ayuda a ver dónde cambia. La e compila, pero no prueba nada.

## UD3 · Funciones

### Métodos: parámetros, retorno, ámbito, sobrecarga y recursividad

**36.** En `public static double mediaDadasNotas(int[] notas)`, `double` es lo que devuelve el método, e `int[] notas`, su parámetro.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un método se declara con lo que devuelve, su nombre y sus parámetros, cada uno con su tipo y su nombre. `static` permite llamarlo sin crear un objeto.

**37.** Un método `void` devuelve `0` cuando termina.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `void` significa que **no devuelve nada**. En un método `void`, `return;`, sin valor, lo termina en ese momento.

**38.** Este fragmento imprime `10`.

```java
static void doblar(int n) {
    n = n * 2;
}

// en el main:
int x = 5;
doblar(x);
System.out.println(x);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`5`**. Con un tipo primitivo, el método recibe una **copia del valor**: cambia la copia, y `x` no cambia.

**39.** Este fragmento imprime `10`.

```java
static void doblarPrimero(int[] a) {
    a[0] = a[0] * 2;
}

// en el main:
int[] v = {5, 6};
doblarPrimero(v);
System.out.println(v[0]);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con un array, la copia es de la **referencia**, que apunta al mismo array: si el método cambia su contenido, el original cambia.

**40.** Une cada término con lo que es.

| | Término | | Qué es |
|---|---|---|---|
| 1 | Parámetro | a | El valor que se pasa al llamar al método, en el mismo orden y del mismo tipo |
| 2 | Argumento | b | Lo que el método entrega con `return` |
| 3 | Valor de retorno | c | La parte del código donde existe una variable: el método o el bloque `{ }` donde se declara |
| 4 | Ámbito | d | Un dato que recibe el método, declarado con su tipo y su nombre en la cabecera |
| | | e | Varios métodos con el mismo nombre y distintos parámetros |

1 → **d** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* En `buscarPosNombre(String[] nombres, String nombre)`, `nombres` y `nombre` son los parámetros; al llamar, `buscarPosNombre(nombres, "Pepe")`, `"Pepe"` es un argumento. La e es la **sobrecarga**.

**41.** `media(double a, double b)` y `media(double a, double b, double c)` pueden estar en la misma clase.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es la **sobrecarga**: varios métodos con el mismo nombre y distintos parámetros. Java elige cuál usar según los argumentos.

**42.** Dos métodos con el mismo nombre y los mismos parámetros, que solo cambian en el tipo de retorno, son una sobrecarga válida.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Cambiar solo el tipo de retorno no vale: Java no sabría cuál elegir con los mismos argumentos. `javac` da `method … is already defined`.

**43.** Este fragmento imprime `10`.

```java
static int suma(int n) {
    if (n == 0) {
        return 0;
    }
    return n + suma(n - 1);
}

// en el main:
System.out.println(suma(4));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es un método **recursivo**: se llama a sí mismo con un problema más pequeño. 4 + 3 + 2 + 1 + 0 = 10, y `n == 0` es el caso base, donde para.

**44.** Un método recursivo sin caso base no para nunca y da `StackOverflowError`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **caso base** dice cuándo parar. Sin él, el método se llama a sí mismo una y otra vez, hasta que Java se queda sin espacio para tantas llamadas.

**45.** Dos métodos distintos pueden tener una variable con el mismo nombre sin que choquen.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Cada una solo existe en su método: es su **ámbito**. Lo mismo pasa con las variables declaradas en un `for`, como los `pos` de los pasos 1 y 2 de «CSV notas».

**46.** `buscarPosNombre` devuelve `-1` cuando el nombre no está, porque `-1` no es ninguna posición válida.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es un valor especial para decir «no está». Quien llama lo comprueba antes de usar la posición, y así no se sale del array.

**47.** Con los métodos de `Notas` de «CSV notas» y estos datos, une cada expresión con su valor.

```java
String[] nombres = {"Ana", "Luis", "Marta"};
int[][] notas = {{70, 80, 90}, {95, 60, 50}, {65, 85, 99}};
```

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `buscarPosNombre(nombres, "LUIS")` | a | `80.0` |
| 2 | `buscarPosNombre(nombres, "Pepe")` | b | `Marta` |
| 3 | `mediaDadasNotas(notas[0])` | c | `1` |
| 4 | `nombres[mejorDelTrimestre(notas, 3)]` | d | `-1` |
| | | e | `Luis` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `buscarPosNombre` compara con `equalsIgnoreCase`: encuentra `LUIS` en la posición 1, y con `Pepe` devuelve `-1`. La media de la fila 0 es (70 + 80 + 90) / 3 = `80.0`, un `double`. El trimestre 3 es la columna 2 (90, 50 y 99): gana Marta. Luis es el mejor del 1er trimestre, con 95.

**48.** Con `mejorDelTrimestre(notas, 1)`, este método recorre la columna 1 de la matriz.

```java
public static int mejorDelTrimestre(int[][] notas, int trimestre) {
    int col = trimestre - 1;
    int mejor = 0;
    for (int pos = 1; pos < notas.length; pos++) {
        if (notas[pos][col] > notas[mejor][col]) {
            mejor = pos;
        }
    }
    return mejor;
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Recorre la **columna 0**: `col = trimestre - 1`, porque las columnas empiezan en 0. Si se usara el trimestre como columna, el 3 daría `ArrayIndexOutOfBoundsException: Index 3`.

**49.** En «CSV notas», `actividad()` es `private static void`: se puede usar desde cualquier clase del paquete `dam`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `private` hace que **solo se pueda usar desde su clase**, `Principal`. Lo que se describe es un método sin `public` ni `private`, como los de las opciones del menú, que solo se pueden usar desde las clases de su mismo paquete.

**50.** `mejorDelCurso` reutiliza `mediaDadasNotas` para comparar las medias de cada fila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El mejor del curso es el de mejor media, y la media de una fila ya la calcula `mediaDadasNotas`: un método para cada cosa, sin repetir código.

## UD4 · Arrays, cadenas y regex

### Arrays, matrices y cadenas

**51.** `new int[3]` crea el array `{0, 0, 0}`, y `new String[3]`, uno con `null` en cada posición.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array creado con su tamaño empieza lleno de ceros si es de números, y vacío (`null`) si es de `String`. Uno de `boolean` empieza a `false`.

**52.** Las posiciones de un array de 5 elementos van de la 1 a la 5.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Van de **0** a **`length - 1`**: de la 0 a la 4. Salir de ahí da `ArrayIndexOutOfBoundsException`.

**53.** El tamaño de un array `notas` es `notas.length()`, con paréntesis.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* En un array es **`notas.length`**, sin paréntesis. `length()`, con paréntesis, es el método de `String`.

**54.** Con esta matriz, une cada expresión con su valor.

```java
int[][] notas = {{42, 97, 33}, {57, 40, 88}};
```

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `notas.length` | a | `88` |
| 2 | `notas[0].length` | b | `[57, 40, 88]` |
| 3 | `notas[1][2]` | c | `2` |
| 4 | `Arrays.toString(notas[1])` | d | `3` |
| | | e | `[[42, 97, 33], [57, 40, 88]]` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Una matriz es un array de arrays: `notas.length` es el número de filas, y `notas[0].length`, el de columnas. `notas[1]` es la segunda fila entera, y `notas[1][2]`, su tercer valor. La e es `Arrays.deepToString(notas)`.

**55.** Para mostrar una matriz entera como texto, basta con `Arrays.toString(matriz)`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `Arrays.toString` muestra un array de una dimensión: con una matriz, muestra las referencias de sus filas, algo como `[[I@4dc63996, [I@d716361]`. Para la matriz entera hace falta **`Arrays.deepToString`**.

**56.** Este fragmento imprime `[28, 42, 51, 57, 82]`.

```java
int[] t = {42, 57, 82, 51, 28};
int[] copia = Arrays.copyOf(t, t.length);
Arrays.sort(copia);
System.out.println(Arrays.toString(t));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`[42, 57, 82, 51, 28]`**: se ordena la copia, y se imprime el original, que no cambia. `Arrays.sort` sí cambia el array que recibe.

**57.** Este fragmento imprime `false` y después `true`.

```java
int[] a = {50, 50, 50};
int[] b = {50, 50, 50};
System.out.println(a == b);
System.out.println(Arrays.equals(a, b));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con arrays, `==` compara si son **el mismo** array, y `a` y `b` son dos arrays distintos. `Arrays.equals` compara el contenido, posición a posición.

**58.** Este fragmento imprime `6`, porque las notas son enteras.

```java
int[] notas = {7, 4, 9};
int suma = 0;
for (int nota : notas) {
    suma += nota;
}
System.out.println((double) suma / notas.length);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`6.666666666666667`**: `(double)` convierte la suma en decimal antes de dividir. El for-each da cada valor en `nota`, sin usar posiciones.

**59.** Este fragmento imprime `[4, 5]`.

```java
int[][] tabla = new int[3][2];
for (int fila = 0; fila < tabla.length; fila++) {
    for (int col = 0; col < tabla[0].length; col++) {
        tabla[fila][col] = col + 2 * fila;
    }
}
System.out.println(Arrays.toString(tabla[2]));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La tabla queda `[0, 1]`, `[2, 3]`, `[4, 5]`: la fila `f` empieza en `2 * f` y se le suma la columna. `tabla[2]` es la última fila.

**60.** Una columna de una matriz se puede recorrer con un for-each, igual que una fila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Una fila es un array (`tabla[0]`), pero una columna **no lo es**: sus datos están cada uno en una fila distinta. Se recorren las filas con un índice y la columna queda fija: `tabla[fila][1]`.

**61.** Este fragmento imprime `9`.

```java
int[][] tabla = {{0, 1}, {2, 3}, {4, 5}};
int total = 0;
for (int fila = 0; fila < tabla.length; fila++) {
    total += tabla[fila][1];
}
System.out.println(total);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Suma la segunda columna, la de índice 1: 1 + 3 + 5 = 9. El bucle llega hasta `tabla.length`, el número de filas.

**62.** Con `String uno = "Nombre07";`, une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `uno.substring(6)` | a | `8` |
| 2 | `uno.substring(0, 6)` | b | `o` |
| 3 | `uno.length()` | c | `07` |
| 4 | `uno.charAt(1)` | d | `Nombre` |
| | | e | `7` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Las posiciones empiezan en 0: la `N` es la 0. `substring(6)` va desde la 6 hasta el final; `substring(0, 6)`, de la 0 a la 6, sin incluir la 6. La e es `Integer.parseInt(uno.substring(6))`, que convierte `"07"` en el número 7.

**63.** `"  nombre07 ".trim().equalsIgnoreCase("Nombre07")` da `false`, porque cambian las mayúsculas.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Da **`true`**: `trim()` quita los espacios del principio y del final, y `equalsIgnoreCase` no distingue mayúsculas. Es lo que hace `buscarPosNombre`.

**64.** Este fragmento imprime `[Ana]`.

```java
String nombre = " Ana ";
nombre.trim();
System.out.println("[" + nombre + "]");
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`[ Ana ]`**. Los `String` no cambian: `trim()` devuelve un texto nuevo, que se pierde si no se guarda. Se escribe `nombre = nombre.trim();`.

**65.** Con esta línea de un CSV (valores separados por comas, *comma-separated values*), une cada expresión con su valor.

```java
String linea = "Nombre05; 28 ;74;80";
String[] campos = linea.split(";");
```

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `campos.length` | a | `7480` |
| 2 | `"[" + campos[1] + "]"` | b | `102` |
| 3 | `Integer.parseInt(campos[1].trim()) + Integer.parseInt(campos[2])` | c | `4` |
| 4 | `campos[2] + campos[3]` | d | `[ 28 ]` |
| | | e | `[28]` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* `split(";")` parte la línea por cada `;`: cuatro campos. El segundo conserva los espacios que había alrededor; la e sería con `trim()`. `parseInt` convierte el texto en número: 28 + 74 = 102. Sin convertir, `+` une textos: `"74" + "80"`.

**66.** `String.format("Nombre%02d", 7)` da `"Nombre07"`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `%02d` escribe el entero con dos cifras. Con `%d` saldría `Nombre7`.

**67.** Con `new Random(2627)`, `nextInt(101)` da un entero de 0 a 100, y con la misma semilla salen siempre los mismos números, en cualquier ordenador.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es lo que hace que, en «CSV notas», todo el mundo tenga las mismas notas: la primera línea siempre es `Nombre01;11;60;16`.

**68.** En «CSV notas», `generarLineas(25, 2627)` devuelve un array de 25 líneas.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Devuelve **26**: la posición 0 es la cabecera, `nombre;t1;t2;t3`, y las otras 25, una por nombre. Por eso los bucles que cargan los datos empiezan en 1.

### Expresiones regulares

**69.** `"Nombre07x".matches("Nombre\\d{2}")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `matches` comprueba si **todo** el texto encaja con el patrón, y sobra la `x`.

**70.** Une cada patrón, como se escribe en Java, con el texto que encaja con él usando `matches`.

| | Patrón | | Texto |
|---|---|---|---|
| 1 | `"\\d{5}"` | a | `09:45` |
| 2 | `"\\d{8}[A-Z]"` | b | `Nombre07` |
| 3 | `"Nombre\\d{2}"` | c | `28013` |
| 4 | `"\\d{2}:\\d{2}"` | d | `12345678Z` |
| | | e | `nombre07` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* `\d` es un dígito; `{5}`, exactamente cinco veces; `[A-Z]`, una letra mayúscula. Son un código postal, un DNI (documento nacional de identidad), un nombre de «CSV notas» y una hora. La e no encaja con ninguno: el patrón distingue mayúsculas, y `Nombre` no encaja con `nombre`.

**71.** En Java, el patrón `\d` se escribe `"\\d"`; con una sola barra, `"\d"`, el programa no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Dentro de las comillas de un `String`, `\` sirve para escribir caracteres especiales (`\n`, `\t`). Con una sola barra, `javac` da `illegal escape character`.

**72.** Este fragmento imprime `3` y después `12`, cada uno en una línea.

```java
Pattern patron = Pattern.compile("\\d+");
Matcher m = patron.matcher("Tengo 3 gatos y 12 peces");
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `find()` busca la siguiente coincidencia **dentro** del texto, y devuelve `true` mientras encuentre alguna; `group()` da el trozo encontrado. `\d+` es uno o más dígitos.

## Preguntas adicionales

Optativas, con las mismas reglas, para sustituir preguntas del examen que no se sepan.

**73.** `(int) 7.9` da `8`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Da **`7`**. El *casting* es una conversión explícita y puede perder información: se pierden los decimales, sin redondear. Para redondear está `Math.round`.

**74.** Si `print` recibe un `String`, la llamada `print(5);` no compila, y se arregla con `print("" + 5);`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `5` es un `int`: `javac` da `incompatible types: int cannot be converted to String`. Unido a un texto vacío, se convierte en texto.

**75.** `package dam;` puede ir después de los `import`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es la **primera instrucción** del archivo, antes de cualquier `import`.

**76.** Para ejecutar con `java -cp bin dam.Principal`, `Principal.class` tiene que estar en `bin/dam/`; en cambio, que `Principal.java` esté en `src/dam/` es una convención.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Java busca `dam.Principal` en `bin/dam/Principal.class`: los `.class` tienen que seguir el árbol del paquete, y `javac -d bin` ya los coloca así. Los `.java` pueden estar en cualquier sitio, pero si siguen el árbol, `javac` encuentra solo las clases que no se le pasan.

**77.** Un `for` es lo típico cuando se sabe cuántas veces se repite algo.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Por ejemplo, `for (int i = 1; i <= 10; i++)`. El `while` repite mientras pase algo, y el `do-while`, lo mismo pero con al menos una vuelta.

**78.** Este fragmento imprime `Cargar` y después `Opción no válida`.

```java
int opcion = 2;
switch (opcion) {
    case 1 -> System.out.println("Nueva partida");
    case 2 -> System.out.println("Cargar");
    default -> System.out.println("Opción no válida");
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime solo **`Cargar`**: con flechas, cada caso ejecuta solo lo suyo y nunca sigue con el siguiente.

**79.** Con `continue`, se ejecuta lo que queda de la vuelta actual y después se pasa a la siguiente.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `continue` salta a la siguiente vuelta **sin** ejecutar lo que queda de la actual.

**80.** En la opción 5 de «CSV notas», con el `aprobados++` antes del `if`, el programa dice `Aprobados: 25 de 25`, aunque haya suspensos.

```java
for (int pos = 0; pos < nombres.length; pos++) {
    aprobados++;
    if (notas[pos][col] < 50) {
        continue;
    }
    print(nombres[pos] + " (" + notas[pos][col] + ")");
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `continue` solo se salta lo que va **después** de él. Para que no cuente los suspensos, `aprobados++` va después del `if`.

**81.** Este fragmento lanza una `NullPointerException`.

```java
String[] nombres = new String[3];
System.out.println(nombres[0].length());
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array de `String` creado con su tamaño tiene `null` en cada posición, y `nombres[0].length()` usa algo que vale `null`.

**82.** Un centinela es un valor que indica el final, como el `0` para salir del menú.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es uno de los elementos típicos de los bucles, con el contador (`contador++`) y el acumulador (`suma += numero`).

**83.** Si un programa da un resultado distinto del esperado, se pueden añadir mensajes de control (`print`) que muestran cuánto valen las variables, para ver dónde cambia el valor.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Así se busca dónde deja de salir lo esperado. Cuando se encuentra el fallo, se quitan.

**84.** Un método sin `public` solo se puede usar desde las clases de su mismo paquete.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con `public`, se puede usar desde cualquier clase, también de otros paquetes. Los métodos de las opciones del menú de «CSV notas» van sin `public`.

**85.** En un método `void`, `return;`, sin valor, termina el método en ese momento.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* En «CSV notas», `opcionAprobados` lo usa si el trimestre no existe: no se hace nada más.

**86.** En ValoraPROG, `nuevaValoracion` rellena la fila de la matriz que recibe, pero `total` aumenta en `main`: es un `int`, y un método no puede cambiar un `int` de quien lo llama.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La fila es un array: el método recibe una copia de la referencia y rellena el mismo array. `total` es un primitivo: el método recibiría una copia del valor.

**87.** Este fragmento imprime `6.0`.

```java
static double media(double a, double b) {
    return (a + b) / 2;
}

static double media(double a, double b, double c) {
    return (a + b + c) / 3;
}

// en el main:
System.out.println(media(4, 8, 9));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`7.0`**. Con tres argumentos, Java elige la versión de tres parámetros: (4 + 8 + 9) / 3 = 21 / 3. La de dos daría `6.0` con `media(4, 8)`.

**88.** En ValoraPROG, con este método, `estaEntre(5, 1, 5)` devuelve `false`.

```java
public static boolean estaEntre(int numero, int minimo, int maximo) {
    return numero >= minimo && numero <= maximo;
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Devuelve **`true`**: `5 >= 1` y `5 <= 5` se cumplen las dos (`&&`). Los límites están incluidos.

**89.** `System.out.println(tabla)`, con una matriz `tabla`, imprime su contenido.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime algo como `[[I@548c4f57`, la referencia de la matriz, no su contenido. Se imprime fila a fila con `Arrays.toString`, o entera con `Arrays.deepToString`.

**90.** En «Ausencias», al crear `boolean[][] ausencias = new boolean[10][5];`, todas las casillas valen `false`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array de `boolean` empieza a `false`: al principio, nadie ha faltado. Tiene 10 filas, una por estudiante, y 5 columnas, una por día.

**91.** Para cargar un CSV en arrays, se salta la cabecera, se parte cada línea con `split`, se limpia con `trim` y se convierten los números con `parseInt`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es lo que hacen `cargarNombres` y `cargarNotas` en «CSV notas».

**92.** Este fragmento imprime `[50, 50, 50]`.

```java
int[] a = new int[3];
Arrays.fill(a, 50);
System.out.println(Arrays.toString(a));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `new int[3]` empieza a `[0, 0, 0]`, y `Arrays.fill` pone el mismo valor en todas las posiciones.

**93.** Con este método de «CSV notas», `normalizarNombre("nombre 7")` devuelve `"Nombre07"`.

```java
public static String normalizarNombre(String texto) {
    String limpio = texto.replaceAll("\\s+", "").toLowerCase();
    if (!limpio.matches("nombre\\d{1,2}")) {
        return "";
    }
    int numero = Integer.parseInt(limpio.substring(6));
    return String.format("Nombre%02d", numero);
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `replaceAll("\\s+", "")` quita **todos** los espacios, también los de en medio (`trim` solo quita los de los extremos): queda `nombre7`, que encaja con `nombre\d{1,2}`. `substring(6)` es `"7"`, y `%02d` lo escribe con dos cifras.

**94.** `"12A".matches("\\d{2,3}[a-z]+")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La `A` es mayúscula, y `[a-z]` solo admite minúsculas. Sí encajan `"12a"` y `"123abc"`: de 2 a 3 dígitos y una o más minúsculas.

**95.** `"Nombre07".replaceAll("\\d", "#")` da `"Nombre##"`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `replaceAll` cambia todo lo que encaja con el patrón: cada dígito, por `#`. `replaceFirst` cambiaría solo el primero.

**96.** Este fragmento imprime solo `15001`.

```java
String texto = "DNI 12345678Z, vive en el 15001";
Matcher m = Pattern.compile("\\d{5}").matcher(texto);
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime `12345` y `15001`: `find()` busca trozos, y encuentra también las cinco primeras cifras del DNI. Para que el número vaya suelto, se marca el límite de palabra: `"\\b\\d{5}\\b"`.
