# PROG · Preguntas de práctica de la 1ª evaluación

Ciento doce preguntas para practicar, sin las respuestas. Las 25 primeras son las del examen parcial (P2); las demás son del mismo tipo, ordenadas por unidades. Tienen las mismas reglas que el examen y no tienen duración. Las respuestas, con su explicación y dónde repasarlo, están en [banco-preguntas-solucion.md](banco-preguntas-solucion.md).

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**2.** Con `Random azar = new Random(2627);`, `azar.nextInt(51)` da un entero de 0 a 50.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**3.** `"  nombre07 ".equalsIgnoreCase("Nombre07")` da `false`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**4.** Un `do-while` ejecuta su bloque al menos una vez, aunque la condición sea falsa desde el principio.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**6.** Este fragmento compila y escribe `5`.

```java
// en la clase Auxiliar:
public static void print(String texto) {
    System.out.println(texto);
}
// en el main de Principal:
print(5);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**7.** `"Nombre7".matches("Nombre\\d{2}")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**8.** Une cada instrucción con lo que hace.

| | Instrucción | | Qué hace |
|---|---|---|---|
| 1 | `break` | a | Pasa a la siguiente vuelta del bucle, sin hacer lo que queda de la actual |
| 2 | `continue` | b | Termina el bucle (o el `switch`) en ese momento |
| 3 | `return` | c | Vuelve a empezar el bucle desde la primera vuelta |
| 4 | `while (true)` | d | Repite siempre: solo se sale con `break` o `return` |
| | | e | Sale del método; si devuelve algo, con su valor |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**9.** Dos programas que crean `Random azar = new Random(2627);` obtienen con `azar.nextInt(101)` los mismos números, en el mismo orden.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**10.** Una variable declarada dentro de un método se puede usar desde otro método de la misma clase.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**11.** Une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `String.format("Nombre%02d", 3)` | a | `41;9` |
| 2 | `String.format("Nombre%d", 3)` | b | `Nombre025` |
| 3 | `String.format("%d;%d", 41, 9)` | c | `Nombre03` |
| 4 | `String.format("Nombre%02d", 25)` | d | `Nombre25` |
| | | e | `Nombre3` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**13.** Este fragmento imprime `10`.

```java
int suma = 0;
for (int i = 1; i <= 4; i++) {
    suma += i;
}
System.out.println(suma);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**15.** Este fragmento imprime `1`, `2` y `3`, cada uno en una línea.

```java
Pattern patron = Pattern.compile("\\d+");
Matcher m = patron.matcher("Tengo 12 gatos y 3 peces");
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**16.** `javac` traduce el bytecode (`.class`) a código fuente (`.java`), y `java` ejecuta el código fuente.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**17.** Une cada declaración con lo que crea.

| | Declaración | | Qué crea |
|---|---|---|---|
| 1 | `int[][] notas = new int[30][3];` | a | Una tabla de 12 filas y 5 columnas de valores `true` o `false` |
| 2 | `boolean[][] faltas = new boolean[12][5];` | b | Un array de 30 textos |
| 3 | `int[] notas = new int[5];` | c | Una tabla de 30 filas y 3 columnas de enteros |
| 4 | `String[] nombres = new String[30];` | d | Una tabla de 3 filas y 30 columnas de enteros |
| | | e | Un array de 5 enteros |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**19.** En `public static double mediaDadasNotas(int[] notas)`, `int[]` es lo que devuelve el método, y `double`, el tipo de su parámetro.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**20.** Una clase `Principal` está en el paquete `dam` y se compila con `javac -d bin src/dam/*.java`. Desde la carpeta del proyecto, se ejecuta con `java -cp bin dam.Principal`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**21.** Este fragmento imprime `117`.

```java
String linea = "Nombre12;61;40;77";
String[] campos = linea.split(";");
System.out.println(Integer.parseInt(campos[2]) + Integer.parseInt(campos[3]));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**22.** `public static int buscarPosNombre(String[] nombres, String nombre)` devuelve la posición de `nombre` en `nombres`, sin distinguir mayúsculas ni espacios, o `-1` si no está. Para probarlo, hay que probar también un nombre que no está en la lista.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**23.** La clase `Auxiliar`, del paquete `dam`, tiene los métodos `public static void print(String texto)` y `public static int getInt()`. Sin ningún `import`, una clase de otro paquete los puede llamar sin escribir `Auxiliar.` delante.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**24.** Este fragmento imprime `[Ana]`.

```java
String nombre = " Ana ";
nombre = nombre.trim();
System.out.println("[" + nombre + "]");
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**25.** Un método `void` tiene que terminar siempre con `return;`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## UD1 · Fundamentos de Java

### Tipos, variables, constantes, operadores, comentarios, programas simples y consola

**26.** `7 / 2` da `3` y `7 % 2` da `1`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**27.** Une cada línea con lo que imprime.

| | Línea | | Qué imprime |
|---|---|---|---|
| 1 | `System.out.println("Tienes " + 20 + 1);` | a | `21 años` |
| 2 | `System.out.println("Tienes " + (20 + 1));` | b | `131` |
| 3 | `System.out.println(20 + 1 + " años");` | c | `Tienes 201` |
| 4 | `System.out.println('A' + 'B');` | d | `AB` |
| | | e | `Tienes 21` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**28.** Este fragmento imprime `136`.

```java
String nombre = "Ana García";
System.out.println("" + nombre.charAt(0) + nombre.charAt(4));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**29.** `String` es un tipo primitivo, como `int`, `double`, `char` y `boolean`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**30.** Después de `final int MAXIMO = 100;`, la línea `MAXIMO = 200;` no compila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**31.** `System.out.print("Hola")` escribe `Hola` y salta de línea.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**32.** Une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `Math.sqrt(16)` | a | `12` |
| 2 | `Math.max(7, 12)` | b | `4` |
| 3 | `Math.pow(2, 10)` | c | `4.0` |
| 4 | `"Ana García".indexOf("G")` | d | `1024` |
| | | e | `1024.0` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**33.** Si un método `print` recibe un `String`, la llamada `print(5);` no compila, y se arregla con `print("" + 5);`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Estructura del programa, proyectos, entorno y compilación

**34.** `javac` traduce el código fuente (`.java`) a bytecode (`.class`), y `java` ejecuta ese bytecode en la JVM (máquina virtual de Java).

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**35.** Una clase `Principal` está en el paquete `dam` y se compila con `javac -d bin src/dam/*.java`. Desde la carpeta del proyecto, se ejecuta con `java -cp bin Principal`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**36.** En un proyecto con las clases `Principal` y `Auxiliar` en `src/dam/`, las dos del paquete `dam`, une cada orden, escrita desde la carpeta del proyecto, con lo que hace.

| | Orden | | Qué hace |
|---|---|---|---|
| 1 | `javac -d bin src/dam/*.java` | a | Lista lo que contiene el zip, sin extraer nada |
| 2 | `java -cp bin dam.Principal` | b | Compila las dos clases y deja los `.class` en `bin/dam/` |
| 3 | `zip -r $USER-pr0.zip src/ bin/` | c | Ejecuta el programa: busca `dam.Principal` en `bin/dam/Principal.class` |
| 4 | `unzip -l $USER-pr0.zip` | d | Crea un zip con `src` y `bin` y todo lo que contienen |
| | | e | Compila solo `Principal` y busca `Auxiliar` en `src/dam/` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**37.** La clase `Auxiliar`, del paquete `dam`, tiene los métodos `public static` `print` y `getInt`. Con `import static dam.Auxiliar.*;`, otra clase los llama sin escribir `Auxiliar.` delante.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**38.** `package dam;` puede ir después de los `import`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**39.** Para ejecutar con `java -cp bin dam.Principal`, `Principal.class` tiene que estar en `bin/dam/`; en cambio, que `Principal.java` esté en `src/dam/` es una convención.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Conversiones de tipo y formatos de salida

**40.** Las dos últimas líneas de este fragmento imprimen `57.333333333333336`.

```java
int suma = 42 + 97 + 33;
System.out.println(suma / 3);
System.out.println((double) suma / 3);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**41.** `(int) 7.9` da `8`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**43.** En un `switch` con flechas (`case 1 -> …`) no hace falta `break`: cada caso ejecuta solo lo suyo.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**45.** Un `switch` sirve para comprobar un rango, como `edad < 18 || edad > 65`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**46.** Un menú hecho con `do { … } while (opcion != 0);` y un `switch` dentro se muestra al menos una vez y se repite mientras la opción no sea 0.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**47.** Este fragmento imprime `Cargar` y después `Opción no válida`.

```java
int opcion = 2;
switch (opcion) {
    case 1 -> System.out.println("Nueva partida");
    case 2 -> System.out.println("Cargar");
    default -> System.out.println("Opción no válida");
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Bucles, saltos y control de excepciones

**48.** Un `do-while` comprueba la condición antes de cada vuelta, como un `while`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**50.** `Integer.parseInt("veinte")` lanza una `NumberFormatException`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**53.** `IOException` es una excepción comprobada: Java obliga a tratarla, y sin `try-catch` el programa no compila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**54.** Une cada excepción con cuándo sale.

| | Excepción | | Cuándo sale |
|---|---|---|---|
| 1 | `NumberFormatException` | a | Se usa algo que vale `null` |
| 2 | `ArrayIndexOutOfBoundsException` | b | `Integer.parseInt` recibe un texto que no es un número |
| 3 | `NullPointerException` | c | Falla la lectura de un archivo |
| 4 | `IOException` | d | Se usa una posición fuera del array |
| | | e | Falta un `;` al final de una instrucción |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**55.** Este fragmento compila, pero al ejecutarse lanza una `ArrayIndexOutOfBoundsException`.

```java
int[] a = {1, 2, 3};
System.out.println(a[3]);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**58.** Un `for` es lo típico cuando se sabe cuántas veces se repite algo.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**59.** Con `continue`, se ejecuta lo que queda de la vuelta actual y después se pasa a la siguiente.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**61.** Este fragmento lanza una `NullPointerException`.

```java
String[] nombres = new String[3];
System.out.println(nombres[0].length());
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**62.** Un centinela es un valor que indica el final, como el `0` para salir de un menú.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Probar un programa

**63.** Un caso de prueba es una entrada y la salida que se espera: para un método que suma dos números, «2 y 3» → «5».

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**64.** `buscarPosNombre(String[] nombres, String nombre)` devuelve la posición de `nombre` en `nombres`, sin distinguir mayúsculas ni espacios, o `-1` si no está. Para probarlo, basta con probar nombres que están en la lista.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**65.** Al probar un método que dice quién tiene la mejor nota de un trimestre, que va del 1 al 3, une cada término con su ejemplo.

| | Término | | Ejemplo |
|---|---|---|---|
| 1 | Caso normal | a | `print("col = " + col);`, para ver cuánto vale una variable |
| 2 | Caso límite | b | El trimestre `5`, que no existe |
| 3 | Caso erróneo | c | El trimestre `2` |
| 4 | Mensaje de control | d | El trimestre `3`, el último |
| | | e | `javac -d bin src/dam/*.java` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**66.** Si un programa da un resultado distinto del esperado, se pueden añadir mensajes de control (`print`) que muestran cuánto valen las variables, para ver dónde cambia el valor.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## UD3 · Funciones

### Métodos: parámetros, retorno, ámbito y sobrecarga

**67.** En `public static double mediaDadasNotas(int[] notas)`, `double` es lo que devuelve el método, e `int[] notas`, su parámetro.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**68.** Un método `void` devuelve `0` cuando termina.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**73.** Une cada término con lo que es.

| | Término | | Qué es |
|---|---|---|---|
| 1 | Parámetro | a | El valor que se pasa al llamar al método, en el mismo orden y del mismo tipo |
| 2 | Argumento | b | Lo que el método entrega con `return` |
| 3 | Valor de retorno | c | La parte del código donde existe una variable: el método o el bloque `{ }` donde se declara |
| 4 | Ámbito | d | Un dato que recibe el método, declarado con su tipo y su nombre en la cabecera |
| | | e | Varios métodos con el mismo nombre y distintos parámetros |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**74.** `media(double a, double b)` y `media(double a, double b, double c)` pueden estar en la misma clase.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**75.** Dos métodos con el mismo nombre y los mismos parámetros, que solo cambian en el tipo de retorno, son una sobrecarga válida.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**77.** Si en una clase solo está `static double media(double a, double b, double c)`, la llamada `media(4, 8)` no compila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**78.** Dos métodos distintos pueden tener una variable con el mismo nombre sin que choquen.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**79.** Este fragmento no compila.

```java
for (int i = 0; i < 3; i++) {
    int doble = i * 2;
}
System.out.println(doble);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**80.** `buscarPosNombre(String[] nombres, String nombre)` devuelve `-1` cuando el nombre no está, porque `-1` no es ninguna posición válida.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**82.** Un método declarado `private static void actividad()` en la clase `Principal` se puede usar desde cualquier clase de su paquete.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**83.** Un método sin `public` solo se puede usar desde las clases de su mismo paquete.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**84.** En un método `void`, `return;`, sin valor, termina el método en ese momento.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**85.** Con este método, `estaEntre(5, 1, 5)` devuelve `false`.

```java
public static boolean estaEntre(int numero, int minimo, int maximo) {
    return numero >= minimo && numero <= maximo;
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## UD4 · Arrays, cadenas y regex

### Arrays, matrices y cadenas

**86.** `new int[3]` crea el array `{0, 0, 0}`, y `new String[3]`, uno con `null` en cada posición.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**87.** Las posiciones de un array de 5 elementos van de la 1 a la 5.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**88.** El tamaño de un array `notas` es `notas.length()`, con paréntesis.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**90.** Para mostrar una matriz entera como texto, basta con `Arrays.toString(matriz)`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**91.** `System.out.println(tabla)`, con una matriz `tabla`, imprime su contenido.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**92.** Este fragmento imprime `[28, 42, 51, 57, 82]`.

```java
int[] t = {42, 57, 82, 51, 28};
int[] copia = Arrays.copyOf(t, t.length);
Arrays.sort(copia);
System.out.println(Arrays.toString(t));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**93.** Este fragmento imprime `false` y después `true`.

```java
int[] a = {50, 50, 50};
int[] b = {50, 50, 50};
System.out.println(a == b);
System.out.println(Arrays.equals(a, b));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**94.** Este fragmento imprime `[50, 50, 50]`.

```java
int[] a = new int[3];
Arrays.fill(a, 50);
System.out.println(Arrays.toString(a));
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**95.** Este fragmento imprime `6`, porque las notas son enteras.

```java
int[] notas = {7, 4, 9};
int suma = 0;
for (int nota : notas) {
    suma += nota;
}
System.out.println((double) suma / notas.length);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**97.** Una columna de una matriz se puede recorrer con un for-each, igual que una fila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**98.** Este fragmento imprime `9`.

```java
int[][] tabla = {{0, 1}, {2, 3}, {4, 5}};
int total = 0;
for (int fila = 0; fila < tabla.length; fila++) {
    total += tabla[fila][1];
}
System.out.println(total);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**99.** Al crear `boolean[][] ausencias = new boolean[10][5];`, todas las casillas valen `false`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**100.** Con `String uno = "Nombre07";`, une cada expresión con su valor.

| | Expresión | | Valor |
|---|---|---|---|
| 1 | `uno.substring(6)` | a | `8` |
| 2 | `uno.substring(0, 6)` | b | `o` |
| 3 | `uno.length()` | c | `07` |
| 4 | `uno.charAt(1)` | d | `Nombre` |
| | | e | `7` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**101.** `"  nombre07 ".trim().equalsIgnoreCase("Nombre07")` da `false`, porque cambian las mayúsculas.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**102.** Este fragmento imprime `[Ana]`.

```java
String nombre = " Ana ";
nombre.trim();
System.out.println("[" + nombre + "]");
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**104.** Para cargar un CSV en arrays, se salta la cabecera, se parte cada línea con `split`, se limpia con `trim` y se convierten los números con `parseInt`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**105.** `String.format("Nombre%02d", 7)` da `"Nombre07"`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**106.** Con `new Random(2627)`, `nextInt(101)` da un entero de 0 a 100, y con la misma semilla salen siempre los mismos números, en cualquier ordenador.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Expresiones regulares

**107.** Une cada patrón, como se escribe en Java, con el texto que encaja con él usando `matches`.

| | Patrón | | Texto |
|---|---|---|---|
| 1 | `"\\d{5}"` | a | `09:45` |
| 2 | `"\\d{8}[A-Z]"` | b | `Nombre07` |
| 3 | `"Nombre\\d{2}"` | c | `28013` |
| 4 | `"\\d{2}:\\d{2}"` | d | `12345678Z` |
| | | e | `nombre07` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**108.** En Java, el patrón `\d` se escribe `"\\d"`; con una sola barra, `"\d"`, el programa no compila.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**109.** `"12A".matches("\\d{2,3}[a-z]+")` da `true`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**110.** Este fragmento imprime `3` y después `12`, cada uno en una línea.

```java
Pattern patron = Pattern.compile("\\d+");
Matcher m = patron.matcher("Tengo 3 gatos y 12 peces");
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**111.** Este fragmento imprime solo `15001`.

```java
String texto = "DNI 12345678Z, vive en el 15001";
Matcher m = Pattern.compile("\\d{5}").matcher(texto);
while (m.find()) {
    System.out.println(m.group());
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐
