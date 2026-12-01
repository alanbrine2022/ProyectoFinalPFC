# Solución ingenua: Reconstrucción de cadenas

## 1. Descripción general

La función `reconstruirCadenaIngenuo` tiene como objetivo reconstruir una cadena desconocida utilizando un oráculo.

Recibe dos parámetros:

- `n: Int`: longitud de la cadena original que se desea reconstruir.
- `o: Oraculo`: permite comprobar si una cadena candidata corresponde a la cadena original.

La estrategia consiste en generar todas las cadenas posibles de longitud `n`, utilizando los caracteres del alfabeto, y consultar al oráculo hasta encontrar la solución.

A diferencia de una búsqueda que genera todas las posibilidades previamente, esta implementación genera los candidatos uno por uno y se detiene inmediatamente cuando el oráculo reconoce la cadena correcta.

Es una solución basada en búsqueda exhaustiva, ya que no utiliza propiedades de las subcadenas para reducir el espacio de búsqueda.

## 2. Estructuras de datos utilizadas

### 2.1. Seq[Char]

Es la estructura utilizada para representar las cadenas candidatas.

La variable `actual` contiene la secuencia de caracteres que se está comprobando.

Por ejemplo:

```scala
val actual = Seq('a', 'b')
```

Representa la cadena `"ab"`.

Se utiliza una secuencia inmutable, por lo que las operaciones producen nuevas secuencias en lugar de modificar directamente las existentes.

### 2.2. Alfabeto

Es una secuencia de caracteres que contiene todos los símbolos permitidos para construir las cadenas.

Se utiliza para determinar qué carácter debe aparecer en cada posición y establecer el orden en el que se generan las posibilidades.

### 2.3. Option[Seq[Char]]

La función auxiliar `siguiente` utiliza `Option` para representar si existe una cadena candidata posterior.

Tiene dos resultados posibles:

- `Some(secuencia)`: existe una siguiente cadena.
- `None`: ya se alcanzó la última combinación posible.

Esto permite controlar el final de la búsqueda sin utilizar un contador externo.

## 3. Funcionamiento del algoritmo

La implementación utiliza dos funciones auxiliares:

- `siguiente`: genera la siguiente cadena candidata.
- `buscar`: consulta al oráculo y continúa la búsqueda cuando es necesario.

### 3.1. Función siguiente

```scala
def siguiente(seq: Seq[Char]): Option[Seq[Char]] = {
  if(seq.isEmpty) None
  else {
    val ultima = seq.last
    val resto = seq.init

    val idx = alfabeto.indexOf(ultima)

    if(idx < alfabeto.length - 1) {
      Some(resto :+ alfabeto(idx + 1))
    } else {
      siguiente(resto).map(_ :+ alfabeto.head)
    }
  }
}
```

Esta función calcula la siguiente combinación posible siguiendo el orden del alfabeto.

Para comprenderla, podemos imaginar que cada carácter representa un dígito de un sistema numérico.

Por ejemplo, con el alfabeto:

```scala
Seq('a', 'b', 'c')
```

Podemos establecer la siguiente equivalencia:

| Carácter | Valor |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |

Por lo tanto, las cadenas de longitud dos representan los siguientes valores:

| Cadena | Valor |
|---|---:|
| aa | 0 |
| ab | 1 |
| ac | 2 |
| ba | 3 |
| bb | 4 |
| bc | 5 |
| ca | 6 |
| cb | 7 |
| cc | 8 |

La función `siguiente` implementa este comportamiento sin convertir las cadenas a números.

**Paso 1. Comprobar si la secuencia está vacía.**

```scala
if(seq.isEmpty) None
```

Si no existen caracteres, no hay una siguiente combinación que generar.

**Paso 2. Separar el último carácter del resto de la secuencia.**

```scala
val ultima = seq.last
val resto = seq.init
```

Por ejemplo, si tenemos:

```scala
Seq('a', 'b', 'c')
```

Obtenemos:

- `ultima`: `'c'`
- `resto`: `Seq('a', 'b')`

**Paso 3. Encontrar la posición del último carácter.**

```scala
val idx = alfabeto.indexOf(ultima)
```

Se obtiene la posición del carácter dentro del alfabeto.

Si el alfabeto es `a, b, c`, entonces:

- `a` tiene índice 0.
- `b` tiene índice 1.
- `c` tiene índice 2.

**Paso 4. Incrementar el último carácter.**

```scala
if(idx < alfabeto.length - 1) {
  Some(resto :+ alfabeto(idx + 1))
}
```

Si todavía existen caracteres posteriores en el alfabeto, se reemplaza el último carácter por el siguiente.

Ejemplo:

```text
ab -> ac
```

**Paso 5. Resolver el desbordamiento.**

```scala
else {
  siguiente(resto).map(_ :+ alfabeto.head)
}
```

Si el último carácter ya es el último del alfabeto, se debe reiniciar esa posición y avanzar la posición anterior.

Ejemplo:

```text
ac -> ba
```

Primero se calcula la siguiente combinación del prefijo `a`, obteniendo `b`. Después se agrega el primer carácter del alfabeto, `a`.

El resultado es `ba`.

Este procedimiento se repite recursivamente cuando varias posiciones consecutivas alcanzan el último carácter del alfabeto.

### 3.2. Función buscar

```scala
def buscar(actual: Seq[Char]): Seq[Char] = {
  if(o(actual)) actual
  else {
    siguiente(actual) match {
      case Some(sig) => buscar(sig)
      case None => throw new Exception("No se encontro solucion")
    }
  }
}
```

Esta función controla el proceso de reconstrucción.

**Paso 1. Consultar al oráculo.**

```scala
if(o(actual)) actual
```

Se comprueba si la secuencia actual corresponde a la cadena original.

Si el oráculo devuelve `true`, se devuelve inmediatamente la secuencia.

Esto evita generar y comprobar candidatos innecesarios.

**Paso 2. Generar la siguiente posibilidad.**

```scala
siguiente(actual) match {
  case Some(sig) => buscar(sig)
  case None => throw new Exception("No se encontro solucion")
}
```

Si el oráculo devuelve `false`, se utiliza `siguiente` para obtener el próximo candidato.

Si existe una siguiente combinación, se realiza una nueva llamada recursiva a `buscar`.

Si no existe, significa que se agotaron todas las combinaciones posibles y se lanza una excepción.

Este último caso funciona como una protección ante situaciones en las que no se encuentra una solución.

### 3.3. Inicialización de la búsqueda

```scala
val primera = Seq.fill(n)(alfabeto.head)
buscar(primera)
```

Se genera la primera cadena posible utilizando el primer carácter del alfabeto repetido `n` veces.

Por ejemplo, si:

- `n = 3`
- Alfabeto = `{a, b, c}`

La primera cadena será:

```scala
Seq('a', 'a', 'a')
```

A partir de ella comienza la búsqueda.

## 4. Ejemplo completo de ejecución

Supongamos las siguientes condiciones:

- Alfabeto: `{a, b, c}`.
- Longitud solicitada: `2`.
- Cadena original: `ba`.

La búsqueda comienza con:

```scala
Seq('a', 'a')
```

El algoritmo consulta al oráculo y continúa generando candidatos:

| Iteración | Candidato | Oráculo |
|---:|---|---|
| 1 | aa | false |
| 2 | ab | false |
| 3 | ac | false |
| 4 | ba | true |

Cuando se comprueba `ba`, el oráculo devuelve `true`.

La función retorna inmediatamente:

```scala
Seq('b', 'a')
```

No se generan las combinaciones posteriores:

```text
bb, bc, ca, cb, cc
```

Esto demuestra que la búsqueda se detiene tan pronto como encuentra una solución.

## 5. Análisis del algoritmo

### 5.1. Complejidad temporal

Definimos:

- `k`: cantidad de caracteres del alfabeto.
- `n`: longitud de la cadena original.

El número total de cadenas posibles es:

\[
k^n
\]

En el peor caso, la cadena original corresponde a la última combinación generada.

Por tanto, se realizan hasta:

\[
k^n
\]

consultas al oráculo.

La complejidad de la búsqueda, considerando cada consulta como una operación de costo constante y un costo acotado por cadena para avanzar al siguiente candidato, es:

\[
O(nk^n)
\]

Esta estimación contempla el costo de construir y manipular secuencias de longitud `n`. El costo exacto depende de la implementación concreta de `Seq` y de las operaciones utilizadas.

En el mejor caso, la primera cadena generada es la correcta y solamente se necesita una consulta al oráculo.

### 5.2. Complejidad espacial

El algoritmo almacena principalmente:

- La cadena candidata actual.
- Las secuencias temporales utilizadas por `siguiente`.
- Los resultados intermedios de la operación recursiva.

No almacena todas las combinaciones posibles.

Por ello, su memoria auxiliar es considerablemente menor que la de la implementación anterior, que almacenaba los resultados de las diferentes ramas de búsqueda.

La recursión de `buscar` también depende de la cantidad de candidatos que se deban comprobar, aunque el compilador puede optimizar las llamadas recursivas en posición de cola.

### 5.3. Condiciones de terminación

Existen dos situaciones:

1. El oráculo reconoce la cadena actual y la función devuelve la solución.
2. Se agotan todas las combinaciones posibles y `siguiente` devuelve `None`, provocando una excepción.

Se presupone que:

- `n` es un entero no negativo.
- El alfabeto no está vacío.
- La cadena original tiene longitud `n`.
- Todos sus caracteres pertenecen al alfabeto.
- El oráculo reconoce la cadena original.

Bajo estas condiciones, la solución debe encontrarse antes de agotar las combinaciones.

### 5.4. Limitaciones

- Sigue siendo una búsqueda exhaustiva.
- No reduce el espacio de búsqueda mediante propiedades de las subcadenas.
- En el peor caso debe comprobar todas las combinaciones.
- La generación ordenada de candidatos no evita el crecimiento exponencial.
- El método utiliza una excepción como mecanismo de seguridad cuando no encuentra una solución.

## 6. Conceptos de programación funcional utilizados

| Concepto | Aplicación |
|---|---|
| Inmutabilidad | Se utilizan secuencias que no se modifican directamente. |
| Recursión | `buscar` y `siguiente` se llaman a sí mismas. |
| Funciones auxiliares | Separan la generación de candidatos de su comprobación. |
| Pattern matching | Se utiliza `match` para distinguir `Some` y `None`. |
| Option | Representa la existencia o ausencia de una siguiente combinación. |
| Funciones de orden superior | `map` transforma el resultado recursivo de `siguiente`. |

## 7. Posibles preguntas de sustentación

**¿Por qué se considera una solución ingenua?**

Porque genera las cadenas posibles de manera exhaustiva y consulta al oráculo sin aprovechar propiedades que permitan reducir las posibilidades.

**¿Qué diferencia existe respecto a la versión anterior?**

La versión anterior generaba las posibilidades mediante llamadas recursivas para cada carácter y almacenaba los resultados con `map`. La versión actual genera un único candidato a la vez mediante `siguiente` y detiene la búsqueda cuando encuentra la solución.

**¿Qué hace la función siguiente?**

Calcula la combinación posterior a una cadena siguiendo el orden del alfabeto.

**¿Por qué se parece a un contador?**

Porque incrementa el último carácter disponible y, cuando este llega al final del alfabeto, lo reinicia y avanza la posición anterior. Es equivalente a realizar un incremento en un sistema numérico de base `k`.

**¿Para qué sirve Option?**

Permite indicar si existe una siguiente combinación mediante `Some` o si se agotaron las posibilidades mediante `None`.

**¿Por qué se utiliza seq.init y seq.last?**

Porque permiten separar el último carácter del resto de la secuencia para realizar el incremento correspondiente.

**¿Qué ocurre cuando el último carácter ya es el último del alfabeto?**

Se llama recursivamente a `siguiente` sobre el resto de la secuencia y después se agrega el primer carácter del alfabeto.

**¿El algoritmo comprueba todas las posibilidades?**

No necesariamente. Solamente comprueba las cadenas hasta encontrar una reconocida por el oráculo. En el peor caso sí puede comprobarlas todas.

**¿Qué sucede si encuentra la solución?**

La función `buscar` devuelve inmediatamente la secuencia actual y no genera candidatos adicionales.

**¿Qué sucede si no encuentra una solución?**

Cuando se agotan las combinaciones, `siguiente` devuelve `None` y se lanza una excepción con el mensaje `"No se encontro solucion"`.

**¿Cuál es su complejidad temporal?**

Tiene crecimiento exponencial. Si existen `k` caracteres en el alfabeto y se necesitan `n` posiciones, hay `k^n` candidatos posibles. Considerando el costo de manipular secuencias de longitud `n`, se estima un costo de `O(nk^n)` en el peor caso, suponiendo consultas al oráculo de costo constante.

## 8. Conclusión

La solución ingenua reconstruye una cadena mediante la generación ordenada y exhaustiva de todas las combinaciones posibles.

Su implementación utiliza secuencias inmutables, recursión, pattern matching y el tipo `Option`.

La función `siguiente` permite recorrer las combinaciones de manera similar a un contador numérico de base `k`, mientras que `buscar` comprueba cada candidato mediante el oráculo y detiene inmediatamente la ejecución cuando encuentra la solución.

Esta modificación evita almacenar todas las posibilidades y elimina las llamadas recursivas innecesarias que se realizaban después de encontrar una respuesta en la versión anterior.

Sin embargo, el algoritmo sigue teniendo una complejidad exponencial en el peor caso, por lo que constituye una base para desarrollar soluciones más eficientes.
