# Programación · 1º DAM · Examen parcial (P2) · Simulacro

- **Duración:** 1 hora y 30 minutos.
- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares. Conviene contestar aunque haya dudas: compensa en cuanto se acierta más de una de cada tres veces.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.
- En total, 25 preguntas de 1 punto. **Con 20 puntos se obtiene un 10**: la nota, de 0 a 10, es puntos obtenidos × 10 / 20, y no pasa de 10.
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

**3.** Después de `final int MAXIMO = 100;`, la línea `MAXIMO = 200;` no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `final` la convierte en **constante**, que no cambia: `javac` da `cannot assign a value to final variable MAXIMO`. Por convenio, las constantes van en mayúsculas.

### Estructura del programa, proyectos, entorno y compilación

**4.** Una clase `Principal` está en el paquete `dam` y se compila con `javac -d bin src/dam/*.java`. Desde la carpeta del proyecto, se ejecuta con `java -cp bin Principal`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Sale `ClassNotFoundException: Principal`: falta el paquete. La clase se escribe con su **nombre completo**: `java -cp bin dam.Principal`.

### Conversiones de tipo y formatos de salida

**5.** Las dos últimas líneas de este fragmento imprimen `57.333333333333336`.

```java
int suma = 42 + 97 + 33;
System.out.println(suma / 3);
System.out.println((double) suma / 3);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La primera imprime **`57`**: `int / int` es una división entera. Solo la segunda imprime `57.333333333333336`, porque `(double)` convierte la suma en decimal **antes** de dividir. Con `String.format("%.2f", …)` saldría con dos decimales: `57.33` (o `57,33`, según el idioma del sistema).

## UD2 · Control de flujo y excepciones

### Selección y programas con varias estructuras de control

**6.** Este fragmento imprime solo `Uno`.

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

**7.** En un `switch` con flechas (`case 1 -> …`) no hace falta `break`: cada caso ejecuta solo lo suyo.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es la forma de Java 14 en adelante: nunca sigue con el caso siguiente. Si un caso tiene varias instrucciones, van entre llaves.

### Bucles, saltos y control de excepciones

**8.** Un `do-while` comprueba la condición antes de cada vuelta, como un `while`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La comprueba **después**: por eso se ejecuta al menos una vez. El `while` y el `for` la comprueban antes.

**9.** Este fragmento imprime `10`.

```java
int suma = 0;
for (int i = 1; i <= 4; i++) {
    suma += i;
}
System.out.println(suma);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `suma` es un **acumulador**: 1 + 2 + 3 + 4 = 10.

**10.** Este fragmento imprime `72`, `90` y `61`, cada uno en una línea.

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

**11.** Une cada excepción con cuándo sale.

| | Excepción | | Cuándo sale |
|---|---|---|---|
| 1 | `NumberFormatException` | a | Se usa algo que vale `null` |
| 2 | `ArrayIndexOutOfBoundsException` | b | `Integer.parseInt` recibe un texto que no es un número |
| 3 | `NullPointerException` | c | Falla la lectura de un archivo |
| 4 | `IOException` | d | Se usa una posición fuera del array |
| | | e | Falta un `;` al final de una instrucción |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* Las cuatro son errores de **ejecución**. La e es un error de **compilación**: sale al compilar con `javac`, y el programa no llega a ejecutarse.

### Probar un programa

**12.** `buscarPosNombre(String[] nombres, String nombre)` devuelve la posición de `nombre` en `nombres`, sin distinguir mayúsculas ni espacios, o `-1` si no está. Para probarlo, basta con probar nombres que están en la lista.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Hay que probar los casos normales, los **límites** (el primero, el último) y los **erróneos**. En «CSV notas» se prueban también `nombre02`, en minúsculas, `  Nombre03 `, con espacios, y `Pepe`, que no está.

## UD3 · Funciones

### Métodos: parámetros, retorno, ámbito, sobrecarga y recursividad

**13.** Este fragmento imprime `10`.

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

**14.** Este fragmento imprime `10`.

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

**15.** Dos métodos con el mismo nombre y los mismos parámetros, que solo cambian en el tipo de retorno, son una sobrecarga válida.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Cambiar solo el tipo de retorno no vale: Java no sabría cuál elegir con los mismos argumentos. `javac` da `method … is already defined`.

**16.** Este fragmento imprime `10`.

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

**17.** Un método recursivo sin caso base no para nunca y da `StackOverflowError`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **caso base** dice cuándo parar. Sin él, el método se llama a sí mismo una y otra vez, hasta que Java se queda sin espacio para tantas llamadas.

## UD4 · Arrays, cadenas y regex

### Arrays, matrices y cadenas

**18.** `new int[3]` crea el array `{0, 0, 0}`, y `new String[3]`, uno con `null` en cada posición.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array creado con su tamaño empieza lleno de ceros si es de números, y vacío (`null`) si es de `String`. Uno de `boolean` empieza a `false`.

**19.** Con esta matriz, une cada expresión con su valor.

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

**20.** Este fragmento imprime `[28, 42, 51, 57, 82]`.

```java
int[] t = {42, 57, 82, 51, 28};
int[] copia = Arrays.copyOf(t, t.length);
Arrays.sort(copia);
System.out.println(Arrays.toString(t));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`[42, 57, 82, 51, 28]`**: se ordena la copia, y se imprime el original, que no cambia. `Arrays.sort` sí cambia el array que recibe.

**21.** Este fragmento imprime `false` y después `true`.

```java
int[] a = {50, 50, 50};
int[] b = {50, 50, 50};
System.out.println(a == b);
System.out.println(Arrays.equals(a, b));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con arrays, `==` compara si son **el mismo** array, y `a` y `b` son dos arrays distintos. `Arrays.equals` compara el contenido, posición a posición.

**22.** Con `String uno = "Nombre07";`, une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `uno.substring(6)` | a | `8` |
| 2 | `uno.substring(0, 6)` | b | `o` |
| 3 | `uno.length()` | c | `07` |
| 4 | `uno.charAt(1)` | d | `Nombre` |
| | | e | `7` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Las posiciones empiezan en 0: la `N` es la 0. `substring(6)` va desde la 6 hasta el final; `substring(0, 6)`, de la 0 a la 6, sin incluir la 6. La e es `Integer.parseInt(uno.substring(6))`, que convierte `"07"` en el número 7.

**23.** Este fragmento imprime `[Ana]`.

```java
String nombre = " Ana ";
nombre.trim();
System.out.println("[" + nombre + "]");
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`[ Ana ]`**. Los `String` no cambian: `trim()` devuelve un texto nuevo, que se pierde si no se guarda. Se escribe `nombre = nombre.trim();`.

### Expresiones regulares

**24.** `"Nombre07x".matches("Nombre\\d{2}")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `matches` comprueba si **todo** el texto encaja con el patrón, y sobra la `x`.

**25.** Este fragmento imprime `3` y después `12`, cada uno en una línea.

```java
Pattern patron = Pattern.compile("\\d+");
Matcher m = patron.matcher("Tengo 3 gatos y 12 peces");
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `find()` busca la siguiente coincidencia **dentro** del texto, y devuelve `true` mientras encuentre alguna; `group()` da el trozo encontrado. `\d+` es uno o más dígitos.
