# PROG · Preguntas de práctica de la 1ª evaluación

Ciento doce preguntas para practicar, con la respuesta correcta marcada y una explicación de cada una. Las 25 primeras son las del examen parcial (P2); las demás son del mismo tipo, ordenadas por unidades, y al final de su explicación dicen, entre paréntesis, dónde repasarlo. Tienen las mismas reglas que el examen y no tienen duración.

- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.

Las preguntas de código son fragmentos cortos de Java que se leen; los que usan `Arrays`, `Pattern` o `Matcher` llevan sus `import`, aunque no se muestren.

---

## El examen parcial (P2)

**1.** Con este método, `lineaValida("Nombre05;28;74;100")` devuelve `true`.

```java
public static boolean lineaValida(String linea) {
    return linea.matches("Nombre\\d{2};\\d{1,3};\\d{1,3};\\d{1,3}");
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `Nombre05` tiene las dos cifras que pide `\\d{2}`, y cada nota tiene de una a tres cifras, como pide `\\d{1,3}`: también `100`.

**2.** Con `Random azar = new Random(2627);`, `azar.nextInt(51)` da un entero de 0 a 50.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El límite no se incluye: `nextInt(51)` da de 0 a 50. `nextInt(101)` daría de 0 a 100.

**3.** `"  nombre07 ".equalsIgnoreCase("Nombre07")` da `false`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Sin `trim()`, los espacios del principio y del final siguen ahí, y los textos no son iguales, aunque no se distingan las mayúsculas. Con `"  nombre07 ".trim().equalsIgnoreCase("Nombre07")` daría `true`.

**4.** Un `do-while` ejecuta su bloque al menos una vez, aunque la condición sea falsa desde el principio.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `do-while` comprueba la condición después de cada vuelta, así que la primera siempre se hace. El `while` la comprueba antes.

**5.** Con esta matriz, une cada expresión con su valor.

```java
int[][] notas = {{55, 81, 20}, {64, 38, 90}};
```

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `notas.length` | a | `3` |
| 2 | `notas[0].length` | b | `[64, 38, 90]` |
| 3 | `notas[1][2]` | c | `90` |
| 4 | `Arrays.toString(notas[1])` | d | `[[55, 81, 20], [64, 38, 90]]` |
| | | e | `2` |

1 → **e** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **c** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `notas.length` es el número de filas, 2, y `notas[0].length`, el de columnas de la fila 0, 3. `notas[1][2]` es la fila 1, columna 2: 90. `Arrays.toString(notas[1])` muestra la fila 1. La d no sale con ninguna: `Arrays.toString` muestra una fila, no la matriz entera.

**6.** Este fragmento compila y escribe `5`.

```java
// en la clase Auxiliar:
public static void print(String texto) {
    System.out.println(texto);
}
// en el main de Principal:
print(5);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `print` espera un `String`, y `5` es un `int`: no compila (`incompatible types: int cannot be converted to String`). Se arregla con `print(String.valueOf(5));` o uniendo el número a un texto.

**7.** `"Nombre7".matches("Nombre\\d{2}")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `\\d{2}` pide exactamente dos cifras, y `Nombre7` solo tiene una.

**8.** Une cada instrucción con lo que hace.

| | Instrucción | | Qué hace |
|---|---|---|---|
| 1 | `break` | a | Pasa a la siguiente vuelta del bucle, sin hacer lo que queda de la actual |
| 2 | `continue` | b | Termina el bucle (o el `switch`) en ese momento |
| 3 | `return` | c | Vuelve a empezar el bucle desde la primera vuelta |
| 4 | `while (true)` | d | Repite siempre: solo se sale con `break` o `return` |
| | | e | Sale del método; si devuelve algo, con su valor |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **e** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* `break` no ejecuta ni lo que queda de esta vuelta ni las demás; `continue`, lo que queda de esta, y las demás sí. `return` sale del método entero, aunque esté dentro de un bucle. `while (true)` es un bucle sin fin. Ninguna instrucción vuelve a empezar el bucle desde la primera vuelta.

**9.** Dos programas que crean `Random azar = new Random(2627);` obtienen con `azar.nextInt(101)` los mismos números, en el mismo orden.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La semilla decide qué números salen: con la misma semilla, `nextInt` da siempre los mismos números, en el mismo orden y en cualquier ordenador.

**10.** Una variable declarada dentro de un método se puede usar desde otro método de la misma clase.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Una variable declarada dentro de un método es **local**: solo existe dentro de ese método, y los demás métodos de la clase no la ven. Si otro método la usa, `javac` da `cannot find symbol`; para que otro método trabaje con ese valor, se le pasa como **parámetro**. Por eso dos métodos pueden tener variables con el mismo nombre sin que choquen.

**11.** Une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `String.format("Nombre%02d", 3)` | a | `41;9` |
| 2 | `String.format("Nombre%d", 3)` | b | `Nombre025` |
| 3 | `String.format("%d;%d", 41, 9)` | c | `Nombre03` |
| 4 | `String.format("Nombre%02d", 25)` | d | `Nombre25` |
| | | e | `Nombre3` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **e** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* `%02d` escribe el entero con dos cifras como mínimo: `3` sale `03`, y `25`, que ya tiene dos, sale igual. `%d` lo escribe tal cual. Cada `%d` se cambia por su valor, en orden. La b, `Nombre025`, no sale nunca.

**12.** Este fragmento imprime `4`, el número total de faltas.

```java
boolean[][] faltas = {
    {true, false, false, true, false},
    {false, false, false, false, false},
    {true, true, false, false, false}
};
int total = 0;
for (boolean[] fila : faltas) {
    for (boolean falta : fila) {
        if (falta) {
            total++;
        }
    }
}
System.out.println(total);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `for` de fuera da cada fila, un `boolean[]`, y el de dentro, cada casilla de esa fila: `total` cuenta todas las casillas que valen `true`, 2 + 0 + 2.

**13.** Este fragmento imprime `10`.

```java
int suma = 0;
for (int i = 1; i <= 4; i++) {
    suma += i;
}
System.out.println(suma);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Suma 1 + 2 + 3 + 4 = 10: con `i <= 4`, el bucle llega hasta el 4. Con `i <= 5` saldría 15.

**14.** Con `mejorDelTrimestre(notas, 3)`, este método recorre la columna 2 de la matriz.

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `col = trimestre - 1`: con el trimestre 3, `col` vale **2**, porque las columnas empiezan en 0 y los trimestres, en 1. `mejor` empieza en 0, así que la fila 0 ya cuenta, y el `for` va cambiando `pos`, la **fila**, de 1 a la última, mientras `col` se queda fija: compara `notas[pos][2]` con `notas[mejor][2]`. Así mira la nota de la columna 2 de cada fila, es decir, recorre la **columna 2**.

**15.** Este fragmento imprime `1`, `2` y `3`, cada uno en una línea.

```java
Pattern patron = Pattern.compile("\\d+");
Matcher m = patron.matcher("Tengo 12 gatos y 3 peces");
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `find()` busca la **siguiente** coincidencia del patrón en el texto, y `group()` da el trozo encontrado. `\\d+` encaja con **una o más cifras seguidas** y se queda con todas las que van juntas: la primera vez encuentra `12` entero, no `1`, y la segunda, `3`. Después ya no quedan cifras, `find()` da `false` y el bucle termina. Imprime `12` y `3`.

**16.** `javac` traduce el bytecode (`.class`) a código fuente (`.java`), y `java` ejecuta el código fuente.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es al revés: `javac` traduce el código fuente (`.java`) a bytecode (`.class`), y `java` ejecuta ese bytecode en la JVM. Después de cambiar un `.java`, hay que volver a compilar.

**17.** Une cada declaración con lo que crea.

| | Declaración | | Qué crea |
|---|---|---|---|
| 1 | `int[][] notas = new int[30][3];` | a | Una tabla de 12 filas y 5 columnas de valores `true` o `false` |
| 2 | `boolean[][] faltas = new boolean[12][5];` | b | Un array de 30 textos |
| 3 | `int[] notas = new int[5];` | c | Una tabla de 30 filas y 3 columnas de enteros |
| 4 | `String[] nombres = new String[30];` | d | Una tabla de 3 filas y 30 columnas de enteros |
| | | e | Un array de 5 enteros |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **e** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Delante del nombre va el tipo: `String[]` es un array de textos, `int[]` uno de enteros, y con dos pares de corchetes, `int[][]` o `boolean[][]`, es una tabla. En `new`, el primer número es el de filas y el segundo, el de columnas: `new int[30][3]` son 30 filas de 3 notas. La d sería `new int[3][30]`.

**18.** Este fragmento imprime `72` y `90`, cada uno en una línea.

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `continue` se salta las notas de menos de 50 (35 y 48), y `break` termina el bucle al llegar a 100: el 61, que va detrás, no se imprime.

**19.** En `public static double mediaDadasNotas(int[] notas)`, `int[]` es lo que devuelve el método, y `double`, el tipo de su parámetro.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es al revés: delante del nombre va lo que devuelve, `double`, y entre paréntesis, el parámetro con su tipo, `int[] notas`.

**20.** Una clase `Principal` está en el paquete `dam` y se compila con `javac -d bin src/dam/*.java`. Desde la carpeta del proyecto, se ejecuta con `java -cp bin dam.Principal`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `javac -d bin` deja los `.class` en `bin`, dentro de una carpeta por paquete: `bin/dam/Principal.class`. `-cp bin` indica a `java` la carpeta de la que cuelga el paquete, y la clase se escribe con su **nombre completo**, con el paquete: `dam.Principal`, que `java` busca en `bin/dam/`. Con `java -cp bin Principal` saldría `ClassNotFoundException`.

**21.** Este fragmento imprime `117`.

```java
String linea = "Nombre12;61;40;77";
String[] campos = linea.split(";");
System.out.println(Integer.parseInt(campos[2]) + Integer.parseInt(campos[3]));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `split(";")` parte la línea en cuatro campos; `campos[2]` es `"40"` y `campos[3]`, `"77"`. `Integer.parseInt` los convierte en números y se suman: 40 + 77. Sin convertirlos, `+` uniría los textos: `"4077"`.

**22.** `public static int buscarPosNombre(String[] nombres, String nombre)` devuelve la posición de `nombre` en `nombres`, sin distinguir mayúsculas ni espacios, o `-1` si no está. Para probarlo, hay que probar también un nombre que no está en la lista.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un caso de prueba es una entrada y la salida que se espera. Hay que probar los casos que funcionan y los que no: un nombre que está, uno con otras mayúsculas o espacios, y uno que no está, que tiene que devolver `-1`.

**23.** La clase `Auxiliar`, del paquete `dam`, tiene los métodos `public static void print(String texto)` y `public static int getInt()`. Sin ningún `import`, una clase de otro paquete los puede llamar sin escribir `Auxiliar.` delante.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Para llamarlos sin escribir `Auxiliar.` delante hace falta `import static dam.Auxiliar.*;`. Sin ningún `import`, desde otro paquete hay que escribir el nombre completo: `dam.Auxiliar.print(…)`.

**24.** Este fragmento imprime `[Ana]`.

```java
String nombre = " Ana ";
nombre = nombre.trim();
System.out.println("[" + nombre + "]");
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `trim()` no cambia el texto: devuelve uno nuevo, sin los espacios. Aquí se guarda en `nombre`, así que se imprime sin espacios.

**25.** Un método `void` tiene que terminar siempre con `return;`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Un método `void` termina al llegar a su última línea. `return;`, sin valor, solo hace falta para terminarlo antes.

## UD1 · Fundamentos de Java

### Tipos, variables, constantes, operadores, comentarios, programas simples y consola

**26.** `7 / 2` da `3` y `7 % 2` da `1`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Entre dos enteros, `/` es una **división entera**: da el cociente y se pierden los decimales, sin redondear. `%` da el **resto**: 7 = 2 × 3 + 1. Lo que se suele confundir es esperar `3.5`: para obtenerlo, uno de los dos tiene que ser decimal, como en `(double) 7 / 2` o `7.0 / 2`. *(Apuntes de la UD1, apartado 4; cuestionario C1, pregunta 38.)*

**27.** Une cada línea con lo que imprime.

| | Línea | | Qué imprime |
|---|---|---|---|
| 1 | `System.out.println("Tienes " + 20 + 1);` | a | `21 años` |
| 2 | `System.out.println("Tienes " + (20 + 1));` | b | `131` |
| 3 | `System.out.println(20 + 1 + " años");` | c | `Tienes 201` |
| 4 | `System.out.println('A' + 'B');` | d | `AB` |
| | | e | `Tienes 21` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **e** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `+` se calcula de izquierda a derecha. En la 1, `"Tienes " + 20` ya es un texto, y a un texto se le **une** el `1`: sale `201`. En la 2, los paréntesis hacen que primero se **sume** `20 + 1`. En la 3, la suma va antes que el texto, así que se suma y después se une. En la 4 no hay ningún `String`: un `char` es, por dentro, un número, su código, y `'A' + 'B'` suma 65 + 66 = 131. La d sería `"" + 'A' + 'B'`, con un texto vacío delante. *(Apuntes de la UD1, apartados 3 y 4; cuestionario C1, preguntas 28 y 34.)*

**28.** Este fragmento imprime `136`.

```java
String nombre = "Ana García";
System.out.println("" + nombre.charAt(0) + nombre.charAt(4));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`AG`**. `charAt` da el carácter de una posición, contando desde 0: la `A` está en la 0 y la `G`, en la 4 (el espacio también cuenta). Como `""` va primero, todo lo que viene detrás se une como texto. Saldría `136` con `"" + (nombre.charAt(0) + nombre.charAt(4))`: los paréntesis hacen que primero se sumen los códigos de los dos `char`, 65 + 71, y después se une el número al texto. *(Apuntes de la UD1, apartados 3 y 7; cuestionario C1, pregunta 34.)*

**29.** `String` es un tipo primitivo, como `int`, `double`, `char` y `boolean`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `String` es una **clase**: un texto, entre comillas dobles (`"Ana"`), con sus métodos, como `length()` o `trim()`. Los tipos primitivos son los enteros (`byte`, `short`, `int`, `long`), los decimales (`float`, `double`), `char`, un carácter entre comillas simples (`'A'`), y `boolean`. Por ser una clase, un `String` se compara con `equals` y no con `==`. *(Apuntes de la UD1, apartado 3; cuestionario C1, pregunta 36.)*

**30.** Después de `final int MAXIMO = 100;`, la línea `MAXIMO = 200;` no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `final` convierte la variable en **constante**: después de darle valor, no se puede cambiar. `javac` da `cannot assign a value to final variable MAXIMO`, así que es un error de compilación y el programa no llega a ejecutarse. Por convenio, las constantes se escriben en mayúsculas. Sin `final`, `MAXIMO = 200;` compilaría y la variable pasaría a valer 200. *(Apuntes de la UD1, apartado 3.)*

**31.** `System.out.print("Hola")` escribe `Hola` y salta de línea.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `print` escribe sin saltar de línea: lo siguiente que se escriba sale a continuación, en la misma línea. El que escribe y salta es **`println`**. Para dar formato están `printf` y `String.format`, con `%d`, `%.2f`, `%s` y `%n`, que es el salto de línea. *(Apuntes de la UD1, apartado 6.)*

**32.** Une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `Math.sqrt(16)` | a | `12` |
| 2 | `Math.max(7, 12)` | b | `4` |
| 3 | `Math.pow(2, 10)` | c | `4.0` |
| 4 | `"Ana García".indexOf("G")` | d | `1024` |
| | | e | `1024.0` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **e** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* `Math.sqrt` (raíz cuadrada) y `Math.pow` (potencia) devuelven siempre un `double`, aunque el resultado sea exacto: por eso salen `4.0` y `1024.0`. `Math.max` con dos `int` devuelve un `int`. `indexOf` da la posición donde empieza un texto, contando desde 0, o `-1` si no está. La d es la trampa: es el valor de `Math.pow(2, 10)`, pero sin el decimal que lleva un `double`. *(Apuntes de la UD1, apartado 7; cuestionario C1, preguntas 31 y 33.)*

**33.** Si un método `print` recibe un `String`, la llamada `print(5);` no compila, y se arregla con `print("" + 5);`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `5` es un `int`, y el método espera un `String`: `javac` da `incompatible types: int cannot be converted to String`. Al unirlo a un texto vacío, `"" + 5` es el texto `"5"`. También vale `String.valueOf(5)`. Java no convierte solo un número en texto al pasarlo a un método; solo lo hace al unirlo con `+` a otro texto. *(Apuntes de la UD1, apartado 7; cuestionario C1, pregunta 30.)*

### Estructura del programa, proyectos, entorno y compilación

**34.** `javac` traduce el código fuente (`.java`) a bytecode (`.class`), y `java` ejecuta ese bytecode en la JVM (máquina virtual de Java).

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **bytecode** no depende del sistema operativo: lo ejecuta la JVM, y por eso un programa Java funciona igual en Windows, Linux y macOS. El JDK (*Java Development Kit*, kit de desarrollo de Java) trae el compilador y la JVM. Lo que se suele olvidar es que `java` ejecuta los `.class`, no el código fuente: después de cambiar un `.java`, hay que volver a compilar. *(Apuntes de la UD1, apartado 2.)*

**35.** Una clase `Principal` está en el paquete `dam` y se compila con `javac -d bin src/dam/*.java`. Desde la carpeta del proyecto, se ejecuta con `java -cp bin Principal`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Sale `ClassNotFoundException: Principal`. Con `package dam;`, el nombre completo de la clase lleva el paquete delante, y a `java` se le da ese nombre: `java -cp bin dam.Principal`. `-cp bin` dice dónde buscar, y Java busca `dam.Principal` en `bin/dam/Principal.class`. Tampoco valen una ruta (`java bin/dam/Principal`) ni la extensión (`dam.Principal.class`): `java` recibe nombres de clase, y `javac`, rutas de archivo. *(Apuntes de la UD1, apartado 2; cuestionario C1, pregunta 35.)*

**36.** En un proyecto con las clases `Principal` y `Auxiliar` en `src/dam/`, las dos del paquete `dam`, une cada orden, escrita desde la carpeta del proyecto, con lo que hace.

| | Orden | | Qué hace |
|---|---|---|---|
| 1 | `javac -d bin src/dam/*.java` | a | Lista lo que contiene el zip, sin extraer nada |
| 2 | `java -cp bin dam.Principal` | b | Compila las dos clases y deja los `.class` en `bin/dam/` |
| 3 | `zip -r $USER-pr0.zip src/ bin/` | c | Ejecuta el programa: busca `dam.Principal` en `bin/dam/Principal.class` |
| 4 | `unzip -l $USER-pr0.zip` | d | Crea un zip con `src` y `bin` y todo lo que contienen |
| | | e | Compila solo `Principal` y busca `Auxiliar` en `src/dam/` |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* `-d bin` es la carpeta de destino de los `.class`: si no existe, `javac` la crea, con una carpeta por paquete. `-cp bin` (el *classpath*) dice dónde buscarlos al ejecutar. En `zip`, `-r` incluye las subcarpetas y todo lo que tienen dentro, y `$USER` es el nombre de usuario de Linux. `unzip -l` lista sin extraer. La e la hace `javac -d bin -sourcepath src src/dam/Principal.java`: se le pasa solo `Principal` y busca las clases que usa en el árbol de `src`. *(Apuntes de la UD1, apartado 2, «Paquetes, carpetas y compilación».)*

**37.** La clase `Auxiliar`, del paquete `dam`, tiene los métodos `public static` `print` y `getInt`. Con `import static dam.Auxiliar.*;`, otra clase los llama sin escribir `Auxiliar.` delante.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `import static paquete.Clase.*;` importa los miembros estáticos de esa clase, y `.*` quiere decir todos: después se escribe `print("Hola")` en lugar de `Auxiliar.print("Hola")`. Un `import` siempre necesita la forma `paquete.Clase`: si `Auxiliar` no estuviera en ningún paquete, `import static Auxiliar.*;` no compilaría (`cannot find symbol`). *(Apuntes de la UD1, apartado 1.)*

**38.** `package dam;` puede ir después de los `import`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `package` es la **primera instrucción** del archivo, antes de cualquier `import`; si va después, el archivo no compila. Desde esa línea, el nombre completo de la clase lleva el paquete delante (`dam.Principal`), y la línea `package` decide en qué carpeta de `bin` deja `javac -d bin` el `.class`. *(Apuntes de la UD1, apartado 1.)*

**39.** Para ejecutar con `java -cp bin dam.Principal`, `Principal.class` tiene que estar en `bin/dam/`; en cambio, que `Principal.java` esté en `src/dam/` es una convención.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Java busca `dam.Principal` en `bin/dam/Principal.class`: los `.class` **tienen que** seguir el árbol del paquete, y `javac -d bin` ya los coloca así. Los `.java` pueden estar en cualquier sitio, porque `javac` compila los archivos que se le pasan estén donde estén. La convención sirve para algo: si los `.java` siguen el árbol, `javac` encuentra solo las clases que no se le han pasado. *(Apuntes de la UD1, apartado 2, «Paquetes, carpetas y compilación».)*

### Conversiones de tipo y formatos de salida

**40.** Las dos últimas líneas de este fragmento imprimen `57.333333333333336`.

```java
int suma = 42 + 97 + 33;
System.out.println(suma / 3);
System.out.println((double) suma / 3);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La primera imprime **`57`**: 172 / 3 entre dos `int` es una división entera. Solo la segunda imprime `57.333333333333336`, porque `(double)` convierte la suma en decimal **antes** de dividir. Se suele confundir con `(double) (suma / 3)`, que convierte después de la división entera y da `57.0`. Para dejar dos decimales: `String.format("%.2f", …)`, que da `57.33` o `57,33`, según el idioma del sistema. *(Apuntes de la UD1, apartado 5; cuestionario C2, pregunta 32.)*

**41.** `(int) 7.9` da `8`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Da **`7`**. El *casting* es una conversión explícita: se pide con el tipo entre paréntesis y puede perder información. Al pasar a `int`, se pierden los decimales, sin redondear. Para redondear está `Math.round(7.9)`, que da `8`. La conversión implícita, de un tipo pequeño a uno mayor, como `double d = 5;`, la hace Java sola, porque no pierde nada. *(Apuntes de la UD1, apartado 5; cuestionario C1, pregunta 38.)*

## UD2 · Control de flujo y excepciones

### Selección y programas con varias estructuras de control

**42.** Este fragmento imprime solo `Uno`.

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

*Por qué:* Imprime `Uno` y `Dos`. En el `switch` clásico, cada `case` termina con `break`; si falta, se ejecuta también el `case` siguiente, hasta llegar a un `break`. Con `opcion = 2` saldría solo `Dos`, y con cualquier otro valor, `Otra`, por el `default`. *(Apuntes de la UD2, apartado 1; cuestionario C1, pregunta 40.)*

**43.** En un `switch` con flechas (`case 1 -> …`) no hace falta `break`: cada caso ejecuta solo lo suyo.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es la forma de Java 14 en adelante: nunca sigue con el caso siguiente. Si un caso tiene varias instrucciones, van entre llaves `{ }`. En el clásico (`case 1:`), en cambio, el `break` hace falta en cada caso. *(Apuntes de la UD2, apartado 1.)*

**44.** Este fragmento imprime `Aprobado`.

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

*Por qué:* `50 < 50` es falso, así que pasa al `else if`, y `50 < 70` es verdadero. En una cadena de `if` y `else if`, en cuanto se cumple una condición se ejecuta su bloque y las demás ya no se miran. Con `nota = 70` saldría `Notable`, porque `70 < 70` también es falso; con `nota = 49`, `Suspenso`. *(Apuntes de la UD2, apartado 1.)*

**45.** Un `switch` sirve para comprobar un rango, como `edad < 18 || edad > 65`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Los rangos y las condiciones con varias variables se comprueban con **`if`**. El `switch` compara el valor de una variable con una lista de valores concretos (`case 1:`, `case 2:`…), y por eso es lo típico para un menú de opciones. *(Apuntes de la UD2, apartado 1; cuestionario C1, pregunta 40.)*

**46.** Un menú hecho con `do { … } while (opcion != 0);` y un `switch` dentro se muestra al menos una vez y se repite mientras la opción no sea 0.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `do-while` comprueba la condición al final, así que el menú sale siempre una vez antes de preguntar si se sale. Dentro, el `switch` elige qué hacer con cada opción, y el `default` recoge las que no están en el menú. Con un `while` habría que dar a `opcion` un valor inicial distinto de 0 para que entrara la primera vez. *(Apuntes de la UD2, apartados 1 y 2; cuestionario C1, pregunta 39.)*

**47.** Este fragmento imprime `Cargar` y después `Opción no válida`.

```java
int opcion = 2;
switch (opcion) {
    case 1 -> System.out.println("Nueva partida");
    case 2 -> System.out.println("Cargar");
    default -> System.out.println("Opción no válida");
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime solo **`Cargar`**: con flechas, cada caso ejecuta solo lo suyo y nunca sigue con el siguiente. Lo que se describe pasaría en un `switch` clásico sin `break` en el `case 2`. Con `opcion = 5` saldría `Opción no válida`. *(Apuntes de la UD2, apartado 1.)*

### Bucles, saltos y control de excepciones

**48.** Un `do-while` comprueba la condición antes de cada vuelta, como un `while`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La comprueba **después**: por eso se ejecuta al menos una vez. El `while` y el `for` la comprueban antes, y pueden no ejecutarse nunca si la condición es falsa desde el principio. *(Apuntes de la UD2, apartado 2; cuestionario C1, pregunta 39.)*

**49.** Este fragmento imprime `72`, `90` y `61`, cada uno en una línea.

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

*Por qué:* Imprime solo `72` y `90`. Con 35 y 48, `continue` se salta el resto de la vuelta y pasa a la siguiente, así que no se imprimen. Al llegar al 100, `break` termina el bucle entero, y el 61, que va después, ya no se mira. Lo que se suele confundir es pensar que `break` solo se salta el 100, como haría `continue`. *(Apuntes de la UD2, apartado 3; cuestionario C2, pregunta 36.)*

**50.** `Integer.parseInt("veinte")` lanza una `NumberFormatException`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `Integer.parseInt` solo convierte textos que son números enteros, como `"20"`; con letras, lanza la excepción. Si nadie la recoge con `try-catch`, el programa termina con un mensaje de error: `For input string: "veinte"`. `Double.parseDouble` hace lo mismo con los decimales, que se escriben con punto. *(Apuntes de la UD2, apartado 4; cuestionario C1, pregunta 41.)*

**51.** Este fragmento imprime `No es un número` y después `Fin`.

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

*Por qué:* `parseInt("8a")` lanza la excepción: el resto del `try` no se ejecuta, tampoco el `println` de `Número`. Salta al `catch`, y después el programa sigue con lo que va detrás, `Fin`. Con `"8"` no habría excepción: saldrían `Número: 8` y `Fin`, y el `catch` no se ejecutaría. *(Apuntes de la UD2, apartado 4.)*

**52.** En este método `getInt` (`print` escribe un texto y `teclado` es un `Scanner`), si se escribe `hola`, se ejecuta el `break` y después el `catch`.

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

*Por qué:* Si `parseInt` falla, el resto del `try` no se ejecuta, **tampoco el `break`**: salta al `catch`, que avisa, y el `while (true)` vuelve a empezar y pregunta otra vez. Solo con un número se llega al `break`, que sale del bucle, y `return numero` lo devuelve. Por eso el `break` va justo después de `numero = …`. *(Apuntes de la UD2, apartados 3 y 4.)*

**53.** `IOException` es una excepción comprobada: Java obliga a tratarla, y sin `try-catch` el programa no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Sale cuando falla la lectura de un archivo, y Java obliga a tratarla desde que se compila. `NumberFormatException`, en cambio, no obliga: el programa compila, y la excepción aparece, si aparece, al ejecutarlo. *(Apuntes de la UD2, apartado 4.)*

**54.** Une cada excepción con cuándo sale.

| | Excepción | | Cuándo sale |
|---|---|---|---|
| 1 | `NumberFormatException` | a | Se usa algo que vale `null` |
| 2 | `ArrayIndexOutOfBoundsException` | b | `Integer.parseInt` recibe un texto que no es un número |
| 3 | `NullPointerException` | c | Falla la lectura de un archivo |
| 4 | `IOException` | d | Se usa una posición fuera del array |
| | | e | Falta un `;` al final de una instrucción |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* Las cuatro son errores de **ejecución**: salen al ejecutar con `java` y, si nadie las recoge con `try-catch`, el programa termina. La e es un error de **compilación**: sale al compilar con `javac`, como un nombre mal escrito (`cannot find symbol`), y el programa no llega a ejecutarse. *(Apuntes de la UD1, apartado 2, y de la UD2, apartado 4; cuestionario C1, preguntas 37 y 41.)*

**55.** Este fragmento compila, pero al ejecutarse lanza una `ArrayIndexOutOfBoundsException`.

```java
int[] a = {1, 2, 3};
System.out.println(a[3]);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Las posiciones van de 0 a `length - 1`, de 0 a 2: la 3 no existe. `javac` no lo detecta, porque no comprueba los valores de las posiciones; sale al ejecutar: `Index 3 out of bounds for length 3`. `a[2]` imprimiría `3`, el último. *(Apuntes de la UD4, «Arrays y cadenas», apartado 1, y de la UD2, apartado 4.)*

**56.** Este fragmento imprime `4`.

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

*Por qué:* Imprime **`3`**. `n / 2` es una división entera: 10 → 5 → 2 → 1, una vuelta por cada flecha. Con `n = 1`, `1 > 1` es falso y el bucle termina. `vueltas` es un **contador**. Con `n = 20` serían cuatro vueltas: 20 → 10 → 5 → 2 → 1. *(Apuntes de la UD2, apartado 2.)*

**57.** En este método `getInt` (`print` escribe un texto y `teclado` es un `Scanner`), si se escribe un número, el `while (true)` no termina nunca.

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

*Por qué:* `while (true)` repite siempre, pero tiene una salida: si `parseInt` funciona, se guarda el número y el **`break`** sale del bucle. Después, `return numero` lo devuelve. Lo que no termina nunca es escribir solo textos que no son números: el `catch` avisa y vuelve a preguntar. *(Apuntes de la UD2, apartados 3 y 4.)*

**58.** Un `for` es lo típico cuando se sabe cuántas veces se repite algo.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Por ejemplo, `for (int i = 1; i <= 10; i++)` da diez vueltas. El `while` repite mientras pase algo y puede no ejecutarse nunca; el `do-while` da al menos una vuelta, y por eso se usa en los menús. *(Apuntes de la UD2, apartado 2; cuestionario C1, pregunta 39.)*

**59.** Con `continue`, se ejecuta lo que queda de la vuelta actual y después se pasa a la siguiente.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `continue` salta a la siguiente vuelta **sin** ejecutar lo que queda de la actual. Sirve para saltarse elementos al recorrer un array: por ejemplo, los suspensos al listar los aprobados. *(Apuntes de la UD2, apartado 3.)*

**60.** La última línea que imprime este fragmento es `Aprobados: 2`.

```java
int[] notas = {72, 35, 90, 48};
int aprobados = 0;
for (int i = 0; i < notas.length; i++) {
    aprobados++;
    if (notas[i] < 50) {
        continue;
    }
    System.out.println(notas[i]);
}
System.out.println("Aprobados: " + aprobados);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime `72`, `90` y **`Aprobados: 4`**. El `continue` solo se salta lo que va **después** de él, y `aprobados++` va antes: cuenta todas las notas, también los suspensos. Para que cuente solo las de 50 o más, `aprobados++` va después del `if`, junto al `println`; entonces saldría `Aprobados: 2`. *(Apuntes de la UD2, apartado 3.)*

**61.** Este fragmento lanza una `NullPointerException`.

```java
String[] nombres = new String[3];
System.out.println(nombres[0].length());
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array de `String` creado con su tamaño tiene `null` en cada posición: no hay ningún texto todavía. `nombres[0].length()` usa algo que vale `null`, y eso lanza la excepción. Con `nombres[0] = "Ana";` antes, imprimiría `3`. *(Apuntes de la UD2, apartado 4, y de la UD4, «Arrays y cadenas», apartado 1.)*

**62.** Un centinela es un valor que indica el final, como el `0` para salir de un menú.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es uno de los elementos típicos de los bucles, con el **contador** (`contador++`), que cuenta vueltas o elementos, y el **acumulador** (`suma += numero`), que va sumando. *(Apuntes de la UD2, apartado 2.)*

### Probar un programa

**63.** Un caso de prueba es una entrada y la salida que se espera: para un método que suma dos números, «2 y 3» → «5».

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Se prepara antes de probar, y después se compara lo que sale con lo que debería salir. Si coinciden, ese caso funciona; si no, hay un fallo que buscar. *(Apuntes de la UD2, apartado 5.)*

**64.** `buscarPosNombre(String[] nombres, String nombre)` devuelve la posición de `nombre` en `nombres`, sin distinguir mayúsculas ni espacios, o `-1` si no está. Para probarlo, basta con probar nombres que están en la lista.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Hay que probar los casos normales, los **límites** (el primer nombre y el último de la lista) y los **erróneos**. Aquí, además, lo que el método promete: un nombre escrito en minúsculas, otro con espacios alrededor y uno que no está, que tiene que dar `-1`. Probando solo los que están, nunca se comprueba el `-1`. *(Apuntes de la UD2, apartado 5.)*

**65.** Al probar un método que dice quién tiene la mejor nota de un trimestre, que va del 1 al 3, une cada término con su ejemplo.

| | Término | | Ejemplo |
|---|---|---|---|
| 1 | Caso normal | a | `print("col = " + col);`, para ver cuánto vale una variable |
| 2 | Caso límite | b | El trimestre `5`, que no existe |
| 3 | Caso erróneo | c | El trimestre `2` |
| 4 | Mensaje de control | d | El trimestre `3`, el último |
| | | e | `javac -d bin src/dam/*.java` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Los límites son el primero y el último (el 1 y el 3); los erróneos, lo que no debería aceptarse, como un trimestre que no existe o letras donde va un número. Si sale algo distinto de lo esperado, un **mensaje de control** muestra cuánto vale una variable y ayuda a ver dónde cambia. La e compila, pero no prueba nada. *(Apuntes de la UD2, apartado 5.)*

**66.** Si un programa da un resultado distinto del esperado, se pueden añadir mensajes de control (`print`) que muestran cuánto valen las variables, para ver dónde cambia el valor.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Así se busca el punto en que deja de salir lo esperado: antes de él, la variable vale lo que debe, y después, no. Cuando se encuentra el fallo, los mensajes se quitan. *(Apuntes de la UD2, apartado 5.)*

## UD3 · Funciones

### Métodos: parámetros, retorno, ámbito y sobrecarga

**67.** En `public static double mediaDadasNotas(int[] notas)`, `double` es lo que devuelve el método, e `int[] notas`, su parámetro.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un método se declara con lo que devuelve, su nombre y sus parámetros, cada uno con su tipo y su nombre. `public` permite usarlo desde cualquier clase, y `static`, llamarlo sin crear un objeto. Este recibe un array de enteros y devuelve un decimal, la media. *(Apuntes de la UD3, apartados 1 y 2; cuestionario C1, pregunta 26.)*

**68.** Un método `void` devuelve `0` cuando termina.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `void` significa que **no devuelve nada**: ni `0` ni ningún otro valor. En un método `void`, `return;`, sin valor, lo termina en ese momento. Un método que devuelve algo, en cambio, termina con `return valor;`, y su tipo va delante del nombre: `int`, `double`, `String`… *(Apuntes de la UD3, apartado 1.)*

**69.** Este fragmento imprime `10`.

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

*Por qué:* Imprime **`5`**. Con un tipo primitivo, el método recibe una **copia del valor**: `n` vale 10 dentro del método, pero `x` no cambia. Para que el `main` tuviera el doble, el método tendría que devolverlo (`return n * 2;`) y el `main`, guardarlo: `x = doblar(x);`. *(Apuntes de la UD3, apartado 3; cuestionario C2, pregunta 37.)*

**70.** Este fragmento imprime `10`.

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

*Por qué:* Con un array, la copia es de la **referencia**, que apunta al mismo array: `a` y `v` son el mismo array, y si el método cambia su contenido, el original cambia. Es la diferencia con un `int`, donde la copia es del valor y el original no cambia. *(Apuntes de la UD3, apartado 3; cuestionario C2, pregunta 37.)*

**71.** Este fragmento imprime `4 1`.

```java
static void rellenar(int[] fila, int total) {
    fila[0] = 4;
    total = total + 1;
}

// en el main:
int[] fila = new int[3];
int total = 0;
rellenar(fila, total);
System.out.println(fila[0] + " " + total);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`4 0`**. El array se recibe como una copia de la referencia: el método rellena el mismo array del `main`. `total` es un `int`: el método suma 1 a su copia, y el `total` del `main` sigue en 0. Por eso, cuando un método rellena un array y hay que contar cuántos van, el contador se suma en quien llama, o el método lo devuelve. *(Apuntes de la UD3, apartado 3.)*

**72.** Este fragmento imprime `13`.

```java
static int mayor(int a, int b) {
    if (a > b) {
        return a;
    }
    return b;
}

// en el main:
System.out.println(mayor(3, 8) + mayor(5, 2));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `mayor(3, 8)` devuelve 8 y `mayor(5, 2)`, 5: 8 + 5 = 13. El valor de retorno se puede guardar, usar en una expresión, como aquí, o pasar a otro método. En cuanto se ejecuta un `return`, el método termina: con `a > b`, el `return b;` ya no se alcanza. *(Apuntes de la UD3, apartado 2.)*

**73.** Une cada término con lo que es.

| | Término | | Qué es |
|---|---|---|---|
| 1 | Parámetro | a | El valor que se pasa al llamar al método, en el mismo orden y del mismo tipo |
| 2 | Argumento | b | Lo que el método entrega con `return` |
| 3 | Valor de retorno | c | La parte del código donde existe una variable: el método o el bloque `{ }` donde se declara |
| 4 | Ámbito | d | Un dato que recibe el método, declarado con su tipo y su nombre en la cabecera |
| | | e | Varios métodos con el mismo nombre y distintos parámetros |

1 → **d** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* En `buscarPosNombre(String[] nombres, String nombre)`, `nombres` y `nombre` son los **parámetros**; en la llamada `buscarPosNombre(nombres, "Pepe")`, `"Pepe"` es un **argumento**. Se suelen confundir porque se escriben en el mismo sitio, entre paréntesis: el parámetro, en la declaración, y el argumento, en la llamada. La e es la **sobrecarga**. *(Apuntes de la UD3, apartados 2 y 3.)*

**74.** `media(double a, double b)` y `media(double a, double b, double c)` pueden estar en la misma clase.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es la **sobrecarga**: varios métodos con el mismo nombre y distintos parámetros. Java elige cuál usar según los argumentos de la llamada: `media(4, 8)` usa el de dos, y `media(4, 8, 9)`, el de tres. *(Apuntes de la UD3, apartado 4; cuestionario C2, pregunta 38.)*

**75.** Dos métodos con el mismo nombre y los mismos parámetros, que solo cambian en el tipo de retorno, son una sobrecarga válida.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Cambiar solo el tipo de retorno no vale: con los mismos argumentos, Java no sabría cuál elegir. `javac` da `method … is already defined`. Para sobrecargar, tienen que cambiar los parámetros: cuántos son o de qué tipo. *(Apuntes de la UD3, apartado 4.)*

**76.** Este fragmento imprime `6.0`.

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

*Por qué:* Imprime **`7.0`**. Con tres argumentos, Java elige la versión de tres parámetros: (4 + 8 + 9) / 3 = 21 / 3. `6.0` es lo que daría `media(4, 8)`, con la de dos. Sale con decimal porque los dos métodos devuelven `double`. *(Apuntes de la UD3, apartado 4.)*

**77.** Si en una clase solo está `static double media(double a, double b, double c)`, la llamada `media(4, 8)` no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Al llamar a un método, se pasan los argumentos en el mismo orden, del mismo tipo y tantos como parámetros tiene. Faltando uno, `javac` dice que el método `cannot be applied to given types`. Para que `media(4, 8)` funcione, tiene que haber también una versión de dos parámetros: una sobrecarga. *(Apuntes de la UD3, apartados 2 y 4.)*

**78.** Dos métodos distintos pueden tener una variable con el mismo nombre sin que choquen.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Cada una solo existe en su método: es su **ámbito**. Lo mismo pasa con una variable declarada en un `for`: solo existe dentro de ese bucle, y otro bucle puede declarar otra con el mismo nombre. Lo que no se puede es declarar dos veces la misma variable en el mismo bloque: `variable … is already defined`. *(Apuntes de la UD3, apartado 3; cuestionario C2, pregunta 39.)*

**79.** Este fragmento no compila.

```java
for (int i = 0; i < 3; i++) {
    int doble = i * 2;
}
System.out.println(doble);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `doble` se declara dentro de las llaves del `for`, y solo existe ahí: es su **ámbito**. Fuera del bucle, `javac` no la encuentra y da `cannot find symbol`. Para usarla después, se declara antes del bucle (`int doble = 0;`) y dentro solo se le da valor. *(Apuntes de la UD3, apartado 3; cuestionario C2, pregunta 39.)*

**80.** `buscarPosNombre(String[] nombres, String nombre)` devuelve `-1` cuando el nombre no está, porque `-1` no es ninguna posición válida.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Las posiciones de un array van de 0 a `length - 1`, así que `-1` sirve como valor especial para decir «no está». Quien llama lo comprueba (`if (pos == -1)`) antes de usar la posición, y así no se sale del array. Devolver `0` no serviría, porque 0 es la posición del primero. *(Apuntes de la UD3, apartado 2; cuestionario C2, pregunta 34.)*

**81.** Con `mejorDelTrimestre(notas, 1)`, este método recorre la columna 1 de la matriz.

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

*Por qué:* Recorre la **columna 0**: `col = trimestre - 1`, porque las columnas empiezan en 0 y los trimestres, en 1. Si se usara el trimestre como columna, el 3 daría `ArrayIndexOutOfBoundsException: Index 3`. El método devuelve una **posición**, la fila del mejor, y no su nota: con ella se llega al nombre y a la nota. *(Apuntes de la UD3, apartado 2, y de la UD4, «Arrays y cadenas», apartado 2.)*

**82.** Un método declarado `private static void actividad()` en la clase `Principal` se puede usar desde cualquier clase de su paquete.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `private` hace que **solo se pueda usar desde su clase**, `Principal`. Sin `public` ni `private`, se podría usar desde las clases de su mismo paquete, y con `public`, desde cualquier clase. *(Apuntes de la UD3, apartado 1.)*

**83.** Un método sin `public` solo se puede usar desde las clases de su mismo paquete.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con `public`, se puede usar desde cualquier clase, también de otros paquetes; con `private`, solo desde su clase. Los métodos que solo usa la propia clase o su paquete no necesitan `public`. *(Apuntes de la UD1, apartado 1, y de la UD3, apartado 1.)*

**84.** En un método `void`, `return;`, sin valor, termina el método en ese momento.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Sirve para no seguir cuando un dato no vale: por ejemplo, si el trimestre que se pide no existe, se avisa y se sale con `return;`, sin hacer nada más. Lo que va detrás no se ejecuta. *(Apuntes de la UD3, apartado 1, y de la UD2, apartado 3.)*

**85.** Con este método, `estaEntre(5, 1, 5)` devuelve `false`.

```java
public static boolean estaEntre(int numero, int minimo, int maximo) {
    return numero >= minimo && numero <= maximo;
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Devuelve **`true`**: `5 >= 1` y `5 <= 5` se cumplen las dos, y con `&&` basta con eso. Los límites están incluidos, por `>=` y `<=`. `estaEntre(6, 1, 5)` y `estaEntre(0, 1, 5)` sí devuelven `false`. El método devuelve directamente el resultado de la condición, sin `if`. *(Apuntes de la UD3, apartado 2, y de la UD1, apartado 4.)*

## UD4 · Arrays, cadenas y regex

### Arrays, matrices y cadenas

**86.** `new int[3]` crea el array `{0, 0, 0}`, y `new String[3]`, uno con `null` en cada posición.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array creado con su tamaño empieza lleno de ceros si es de números, de `false` si es de `boolean`, y vacío (`null`) si es de `String`. También se puede crear con sus valores: `{42, 97, 33}`. Su tamaño no cambia después. *(Apuntes de la UD4, «Arrays y cadenas», apartado 1; cuestionario C2, pregunta 30.)*

**87.** Las posiciones de un array de 5 elementos van de la 1 a la 5.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Van de **0** a **`length - 1`**: de la 0 a la 4. Salir de ahí da `ArrayIndexOutOfBoundsException`. Por eso los bucles que recorren un array usan `i < a.length`, y no `i <= a.length`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 1.)*

**88.** El tamaño de un array `notas` es `notas.length()`, con paréntesis.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* En un array es **`notas.length`**, sin paréntesis. `length()`, con paréntesis, es el método de `String` que da el número de caracteres: `"Ana".length()` es 3. Se confunden a menudo porque se llaman igual. *(Apuntes de la UD4, «Arrays y cadenas», apartados 1 y 4.)*

**89.** Con esta matriz, une cada expresión con su valor.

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

*Por qué:* Una matriz es un array de arrays: `notas.length` es el número de filas, y `notas[0].length`, lo que mide la primera fila, el número de columnas. `notas[1]` es la segunda fila entera, y `notas[1][2]`, su tercer valor. La e es `Arrays.deepToString(notas)`, que muestra la matriz entera. *(Apuntes de la UD4, «Arrays y cadenas», apartados 2 y 3; cuestionario C2, pregunta 28.)*

**90.** Para mostrar una matriz entera como texto, basta con `Arrays.toString(matriz)`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `Arrays.toString` muestra un array de una dimensión. Con una matriz, cada elemento es una fila, y muestra sus referencias, algo como `[[I@4dc63996, [I@d716361]`. Para la matriz entera hace falta **`Arrays.deepToString`**, o recorrerla e imprimir cada fila con `Arrays.toString`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 3; cuestionario C2, pregunta 28.)*

**91.** `System.out.println(tabla)`, con una matriz `tabla`, imprime su contenido.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime algo como `[[I@548c4f57`, la referencia de la matriz, no su contenido. Lo mismo pasa con un array de una dimensión: `[I@…`. Se imprime fila a fila con `Arrays.toString`, o entera con `Arrays.deepToString`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 3.)*

**92.** Este fragmento imprime `[28, 42, 51, 57, 82]`.

```java
int[] t = {42, 57, 82, 51, 28};
int[] copia = Arrays.copyOf(t, t.length);
Arrays.sort(copia);
System.out.println(Arrays.toString(t));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`[42, 57, 82, 51, 28]`**. `Arrays.copyOf` crea un array nuevo con los valores, y se ordena la copia; el que se imprime es el original, que no cambia. `Arrays.sort` sí cambia el array que recibe: `Arrays.toString(copia)` daría `[28, 42, 51, 57, 82]`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 3; cuestionario C2, pregunta 29.)*

**93.** Este fragmento imprime `false` y después `true`.

```java
int[] a = {50, 50, 50};
int[] b = {50, 50, 50};
System.out.println(a == b);
System.out.println(Arrays.equals(a, b));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con arrays, `==` compara si son **el mismo** array, y `a` y `b` son dos arrays distintos, aunque tengan los mismos valores. `Arrays.equals` compara el contenido, posición a posición. Con `int[] b = a;`, los dos nombres serían el mismo array y `a == b` daría `true`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 3; cuestionario C2, pregunta 30.)*

**94.** Este fragmento imprime `[50, 50, 50]`.

```java
int[] a = new int[3];
Arrays.fill(a, 50);
System.out.println(Arrays.toString(a));
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `new int[3]` empieza a `[0, 0, 0]`, y `Arrays.fill` pone el mismo valor en todas las posiciones. Sin el `fill`, imprimiría `[0, 0, 0]`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 3; cuestionario C2, pregunta 30.)*

**95.** Este fragmento imprime `6`, porque las notas son enteras.

```java
int[] notas = {7, 4, 9};
int suma = 0;
for (int nota : notas) {
    suma += nota;
}
System.out.println((double) suma / notas.length);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`6.666666666666667`**: (7 + 4 + 9) / 3 = 20 / 3, y `(double)` convierte la suma en decimal antes de dividir. Sin `(double)` saldría `6`, la división entera. El for-each (`for (int nota : notas)`) da cada valor en `nota`, sin usar posiciones. *(Apuntes de la UD4, «Arrays y cadenas», apartado 1, y de la UD1, apartado 5.)*

**96.** Este fragmento imprime `[4, 5]`.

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

*Por qué:* `new int[3][2]` crea 3 filas y 2 columnas. El `for` de fuera recorre las filas, y el de dentro, sus columnas. La tabla queda `[0, 1]`, `[2, 3]`, `[4, 5]`: la fila `f` empieza en `2 * f` y se le suma la columna. `tabla[2]` es la última fila; `tabla[1]` daría `[2, 3]`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 2.)*

**97.** Una columna de una matriz se puede recorrer con un for-each, igual que una fila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Una fila es un array (`tabla[0]`), y se puede recorrer con un for-each. Una columna **no lo es**: sus datos están cada uno en una fila distinta. Se recorren las filas con un índice y la columna queda fija: `tabla[fila][1]`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 2.)*

**98.** Este fragmento imprime `9`.

```java
int[][] tabla = {{0, 1}, {2, 3}, {4, 5}};
int total = 0;
for (int fila = 0; fila < tabla.length; fila++) {
    total += tabla[fila][1];
}
System.out.println(total);
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Suma la segunda columna, la de índice 1: 1 + 3 + 5 = 9. El bucle llega hasta `tabla.length`, el número de filas, y la columna queda fija. Con `tabla[fila][0]` sumaría la primera columna, 0 + 2 + 4 = 6. Para sumar una fila, en cambio, se fija la fila y se mueve la columna hasta `tabla[0].length`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 2.)*

**99.** Al crear `boolean[][] ausencias = new boolean[10][5];`, todas las casillas valen `false`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un array de `boolean` empieza a `false`, igual que uno de números empieza a 0. Tiene 10 filas y 5 columnas: `ausencias.length` es 10 y `ausencias[0].length`, 5. Para preguntar si una casilla es `true` basta con `if (ausencias[e][d])`, sin `== true`. *(Apuntes de la UD4, «Arrays y cadenas», apartados 1 y 2.)*

**100.** Con `String uno = "Nombre07";`, une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `uno.substring(6)` | a | `8` |
| 2 | `uno.substring(0, 6)` | b | `o` |
| 3 | `uno.length()` | c | `07` |
| 4 | `uno.charAt(1)` | d | `Nombre` |
| | | e | `7` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Las posiciones empiezan en 0: la `N` es la 0. `substring(6)` va desde la 6 hasta el final; `substring(0, 6)`, de la 0 a la 6, **sin incluir** la 6. `length()` cuenta los 8 caracteres. La e es `Integer.parseInt(uno.substring(6))`, que convierte el texto `"07"` en el número 7. *(Apuntes de la UD4, «Arrays y cadenas», apartado 4; cuestionario C2, pregunta 31.)*

**101.** `"  nombre07 ".trim().equalsIgnoreCase("Nombre07")` da `false`, porque cambian las mayúsculas.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Da **`true`**: `trim()` quita los espacios del principio y del final, y `equalsIgnoreCase` no distingue mayúsculas. Con `equals` daría `false`, por la `n` minúscula; y sin `trim()`, también, por los espacios. *(Apuntes de la UD4, «Arrays y cadenas», apartado 4; cuestionario C2, pregunta 31.)*

**102.** Este fragmento imprime `[Ana]`.

```java
String nombre = " Ana ";
nombre.trim();
System.out.println("[" + nombre + "]");
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime **`[ Ana ]`**. Los `String` no cambian: `trim()` devuelve un texto nuevo, y si no se guarda, se pierde. Se escribe `nombre = nombre.trim();`, y entonces sí imprimiría `[Ana]`. Lo mismo pasa con `toUpperCase()` y los demás métodos de `String`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 4; cuestionario C2, pregunta 40.)*

**103.** Con esta línea de un CSV (valores separados por comas, *comma-separated values*), une cada expresión con su valor.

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

*Por qué:* `split(";")` parte la línea por cada `;`: cuatro campos. El segundo conserva los espacios que había alrededor, `" 28 "`; la e sería `"[" + campos[1].trim() + "]"`. `Integer.parseInt` convierte el texto en número: 28 + 74 = 102. Sin convertir, `+` une textos: `"74" + "80"` es `"7480"`. *(Apuntes de la UD4, «Arrays y cadenas», apartados 4 y 5; cuestionario C2, pregunta 27.)*

**104.** Para cargar un CSV en arrays, se salta la cabecera, se parte cada línea con `split`, se limpia con `trim` y se convierten los números con `parseInt`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un CSV tiene una línea de cabecera y una línea por registro, con los campos separados por `;` o `,`. La cabecera se salta (los bucles empiezan en la línea 1) porque no son datos: `Integer.parseInt("t1")` lanzaría `NumberFormatException`. *(Apuntes de la UD4, «Arrays y cadenas», apartado 5; cuestionario C2, pregunta 41.)*

**105.** `String.format("Nombre%02d", 7)` da `"Nombre07"`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `%02d` escribe el entero con dos cifras, con un 0 delante si hace falta. Con `%d` saldría `Nombre7`. Otros formatos: `%.2f`, dos decimales; `%5d`, 5 huecos alineado a la derecha, y `%-10s`, 10 huecos alineado a la izquierda. *(Apuntes de la UD4, «Arrays y cadenas», apartado 4; cuestionario C2, pregunta 32.)*

**106.** Con `new Random(2627)`, `nextInt(101)` da un entero de 0 a 100, y con la misma semilla salen siempre los mismos números, en cualquier ordenador.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La **semilla** decide qué números da `Random`: con la misma, salen siempre los mismos y en el mismo orden. Con `new Random(2627)`, los tres primeros `nextInt(101)` son 11, 60 y 16. `nextInt(101)` da de 0 a 100, porque el 101 no está incluido. Con otra semilla saldrían otros números. *(Apuntes de la UD4, «Arrays y cadenas», apartado 5; cuestionario C2, pregunta 26.)*

### Expresiones regulares

**107.** Une cada patrón, como se escribe en Java, con el texto que encaja con él usando `matches`.

| | Patrón | | Texto |
|---|---|---|---|
| 1 | `"\\d{5}"` | a | `09:45` |
| 2 | `"\\d{8}[A-Z]"` | b | `Nombre07` |
| 3 | `"Nombre\\d{2}"` | c | `28013` |
| 4 | `"\\d{2}:\\d{2}"` | d | `12345678Z` |
| | | e | `nombre07` |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* `\d` es un dígito; `{5}`, exactamente cinco veces; `[A-Z]`, una letra mayúscula. Son un código postal, un DNI (documento nacional de identidad), un nombre como `Nombre07` y una hora. La e no encaja con ninguno: el patrón distingue mayúsculas, y `Nombre` no encaja con `nombre`. *(Apuntes de la UD4, «Expresiones regulares», apartado 2; cuestionario C3, pregunta 30.)*

**108.** En Java, el patrón `\d` se escribe `"\\d"`; con una sola barra, `"\d"`, el programa no compila.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Dentro de las comillas de un `String`, `\` sirve para escribir caracteres especiales, como `\n` o `\t`. Para que la expresión regular reciba `\d`, se escribe `"\\d"`: la primera barra indica que la segunda es una barra normal. Con una sola, `javac` da `illegal escape character`. *(Apuntes de la UD4, «Expresiones regulares», apartado 2; cuestionario C3, pregunta 29.)*

**109.** `"12A".matches("\\d{2,3}[a-z]+")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `\d{2,3}` son de 2 a 3 dígitos, y `[a-z]+`, una o más minúsculas. La `A` es mayúscula, y `[a-z]` solo admite minúsculas. Sí encajan `"12a"` y `"123abc"`; no encajan `"1a"` (un solo dígito) ni `"1234a"` (tras tres dígitos queda `4a`). *(Apuntes de la UD4, «Expresiones regulares», apartado 2; cuestionario C3, pregunta 31.)*

**110.** Este fragmento imprime `3` y después `12`, cada uno en una línea.

```java
Pattern patron = Pattern.compile("\\d+");
Matcher m = patron.matcher("Tengo 3 gatos y 12 peces");
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `Pattern.compile` prepara el patrón y `matcher` lo aplica al texto. `find()` busca la siguiente coincidencia **dentro** del texto y devuelve `true` mientras encuentre alguna; por eso va en un `while`. `group()` da el trozo encontrado. `\d+` es uno o más dígitos, así que `12` sale entero y no como `1` y `2`. *(Apuntes de la UD4, «Expresiones regulares», apartado 3; cuestionario C3, pregunta 32.)*

**111.** Este fragmento imprime solo `15001`.

```java
String texto = "DNI 12345678Z, vive en el 15001";
Matcher m = Pattern.compile("\\d{5}").matcher(texto);
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Imprime `12345` y `15001`: `find()` busca trozos, y encuentra también las cinco primeras cifras del DNI. Para que el número vaya suelto, se marca el límite de palabra: `"\\b\\d{5}\\b"`, y entonces solo saldría `15001`. Con `matches`, que exige que encaje el texto entero, `\b` no hace falta. *(Apuntes de la UD4, «Expresiones regulares», apartados 2 y 3.)*

**112.** Con este método, `normalizarNombre("nombre 7")` devuelve `"Nombre07"`.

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

*Por qué:* `replaceAll("\\s+", "")` quita **todos** los espacios, también los de en medio (`trim` solo quita los de los extremos), y `toLowerCase()` pasa a minúsculas: queda `nombre7`, que encaja con `nombre\d{1,2}`. `substring(6)` es `"7"`, y `%02d` lo escribe con dos cifras. Con `"Pepe"` o `"nombre 123"` (tres cifras) devolvería `""`. *(Apuntes de la UD4, «Expresiones regulares», apartado 4; cuestionario C3, pregunta 28.)*
