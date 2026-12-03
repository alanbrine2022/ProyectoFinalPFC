# Reconstrucción de cadenas: Solución ingenua y solución mejorada

## 1. Introducción

El proyecto implementa diferentes estrategias para reconstruir una cadena de caracteres desconocida mediante consultas a un oráculo.

El objetivo es encontrar una secuencia de longitud `n` que satisfaga las condiciones establecidas por el oráculo.

Actualmente se implementan dos estrategias:

- **Solución ingenua:** genera candidatos en orden y los comprueba individualmente.
- **Solución mejorada:** genera múltiples candidatos simultáneamente y descarta aquellos que no cumplen con el oráculo.

Ambas utilizan programación funcional, recursión y colecciones inmutables.

---

# 2. Solución ingenua

## 2.1. Descripción

La solución ingenua genera todas las cadenas posibles de longitud `n`, siguiendo el orden del alfabeto.

Cada candidato se consulta individualmente con el oráculo. Si no corresponde a la cadena original, se genera el siguiente candidato.

El proceso termina cuando se encuentra una coincidencia.

## 2.2. Estructuras de datos

- `Seq[Char]`: representa una cadena candidata.
- `Option[Seq[Char]]`: representa si existe una siguiente combinación.
- `alfabeto`: secuencia de caracteres permitidos.

## 2.3. Funciones auxiliares

### siguiente

Calcula la siguiente combinación posible siguiendo el orden del alfabeto.

Su comportamiento es equivalente al de un contador numérico de base `k`, donde `k` representa la cantidad de caracteres disponibles.

Cuando el último carácter alcanza el final del alfabeto, se reinicia y se incrementa la posición anterior.

### buscar

Consulta al oráculo utilizando la cadena candidata actual.

- Si el oráculo devuelve `true`, retorna inmediatamente la cadena.
- Si devuelve `false`, genera la siguiente combinación y continúa la búsqueda.
- Si se agotan las combinaciones, lanza una excepción.

## 2.4. Complejidad

Sean:

- `k`: cantidad de caracteres del alfabeto.
- `n`: longitud de la cadena.

El número máximo de candidatos es:

\[
k^n
\]

Considerando el costo de manipular secuencias de longitud `n`, la complejidad temporal del peor caso es:

\[
O(nk^n)
\]

La solución no almacena todas las combinaciones, sino que genera una por una.

---

# 3. Solución mejorada

## 3.1. Descripción

La solución mejorada utiliza una estrategia diferente.

En lugar de generar una cadena candidata y comprobarla individualmente, mantiene una colección de posibles cadenas y las extiende simultáneamente.

Después de generar las nuevas posibilidades, utiliza el oráculo para descartar aquellas que no cumplen con sus condiciones.

De esta manera, solamente las cadenas que continúan siendo válidas participan en la siguiente iteración.

La principal ventaja es que evita explorar combinaciones que ya pueden descartarse antes de alcanzar la longitud final.

Esta estrategia depende de una propiedad fundamental del oráculo: debe poder determinar si una secuencia parcial todavía puede conducir a la solución.

## 3.2. Estructuras de datos

### Seq[Seq[Char]]

Es la estructura principal de esta implementación.

Representa una secuencia de cadenas candidatas.

Por ejemplo:

```scala
val sc = Seq(
  Seq('a'),
  Seq('b'),
  Seq('c')
)
```

Contiene tres candidatos independientes: `"a"`, `"b"` y `"c"`.

A diferencia de la solución ingenua, esta implementación necesita mantener varias posibilidades simultáneamente.

### Seq[Char]

Representa cada cadena individual que forma parte de la colección de candidatos.

### Alfabeto

Es la secuencia de caracteres permitidos para extender cada candidato.

### Colección de candidatos filtrados

La variable `siguienteSC` almacena las nuevas posibilidades que han superado la comprobación del oráculo.

## 3.3. Función extender

```scala
def extender(sc: Seq[Seq[Char]]): Seq[Seq[Char]] = {
  sc.flatMap { seq =>
    alfabeto.map { c =>
      seq :+ c
    }
  }.filter(o)
}
```

Esta función es la responsable de generar y filtrar los candidatos.

Se compone de dos operaciones principales.

### Generación mediante flatMap y map

```scala
sc.flatMap { seq =>
  alfabeto.map { c =>
    seq :+ c
  }
}
```

Para cada cadena existente en `sc`, se agregan todos los caracteres del alfabeto.

Por ejemplo, si:

```scala
sc = Seq(
  Seq('a'),
  Seq('b')
)

alfabeto = Seq('a', 'b', 'c')
```

Se generan las siguientes posibilidades:

```text
aa, ab, ac, ba, bb, bc
```

Se utiliza `flatMap` porque permite transformar cada elemento y aplanar los resultados en una única secuencia.

La operación `map` genera las extensiones de cada cadena, mientras que `flatMap` combina todas esas extensiones.

### Filtrado mediante filter

```scala
.filter(o)
```

Después de generar las posibilidades, se consulta al oráculo para cada una.

Solamente se conservan las secuencias para las cuales el oráculo devuelve `true`.

Esto permite descartar candidatos que ya no pueden convertirse en la solución.

La eficacia de esta estrategia depende de que el oráculo reconozca correctamente los prefijos válidos de la cadena original.

## 3.4. Función construir

```scala
def construir(k: Int, sc: Seq[Seq[Char]]): Seq[Char] = {
  if (k == n) {
    sc.head
  } else {
    val siguienteSC = extender(sc)
    construir(k + 1, siguienteSC)
  }
}
```

Esta función controla las iteraciones de la reconstrucción.

Recibe dos parámetros:

- `k`: longitud actual de las cadenas candidatas.
- `sc`: colección de candidatos que continúan siendo válidos.

### Caso base

```scala
if (k == n) {
  sc.head
}
```

Cuando se alcanza la longitud solicitada, se devuelve la primera cadena de la colección.

Esto presupone que existe al menos una solución y que la colección contiene el candidato correcto.

### Caso recursivo

```scala
val siguienteSC = extender(sc)
construir(k + 1, siguienteSC)
```

Si todavía no se alcanza la longitud deseada:

1. Se extienden los candidatos actuales.
2. Se filtran mediante el oráculo.
3. Se almacena el resultado en `siguienteSC`.
4. Se realiza una nueva llamada recursiva aumentando la longitud en uno.

## 3.5. Inicialización

```scala
construir(0, Seq(Seq.empty[Char]))
```

La búsqueda comienza con una colección que contiene una única secuencia vacía.

Esto representa el estado inicial, antes de seleccionar cualquier carácter.

En cada iteración se agrega exactamente un carácter a los candidatos.

## 3.6. Ejemplo de funcionamiento

Supongamos:

- Alfabeto: `{a, b, c}`.
- Longitud: `3`.
- Cadena original: `abc`.

Suponiendo que el oráculo reconoce exactamente los prefijos válidos de la cadena original:

| Iteración | Candidatos generados | Candidatos conservados |
|---|---|---|
| 0 | Secuencia vacía | Secuencia vacía |
| 1 | a, b, c | a |
| 2 | aa, ab, ac | ab |
| 3 | aba, abb, abc | abc |

Al alcanzar la longitud tres, la colección contiene:

```scala
Seq(Seq('a', 'b', 'c'))
```

Por tanto:

```scala
sc.head
```

devuelve:

```scala
Seq('a', 'b', 'c')
```

La cadena ha sido reconstruida.

---

# 4. Comparación entre las soluciones

| Característica | Ingenua | Mejorada |
|---|---|---|
| Estrategia | Búsqueda secuencial | Extensión y filtrado |
| Candidatos | Uno a la vez | Varios simultáneamente |
| Estructura principal | `Seq[Char]` | `Seq[Seq[Char]]` |
| Generación | Función `siguiente` | `flatMap` y `map` |
| Comprobación | Individual | Mediante `filter` |
| Descarte temprano | No | Sí |
| Almacenamiento | Un candidato actual | Colección de candidatos |
| Recursión | Sobre candidatos | Sobre niveles de longitud |

La diferencia fundamental está en cuándo se descartan las posibilidades.

La solución ingenua descarta una cadena cuando alcanza la longitud completa y el oráculo la rechaza.

La solución mejorada descarta una cadena parcial tan pronto como el oráculo indica que no es válida.

---

# 5. Análisis de complejidad de la solución mejorada

Sean:

- `k`: cantidad de caracteres del alfabeto.
- `n`: longitud de la cadena original.

En el peor caso, si el oráculo acepta todos los prefijos posibles hasta alcanzar la longitud final, la cantidad de candidatos puede crecer como:

\[
k^n
\]

Por tanto, la solución mejorada no garantiza una reducción exponencial en todos los casos.

Sin embargo, cuando el oráculo permite descartar tempranamente las secuencias que no son prefijos de la solución, el número de candidatos se reduce considerablemente.

Por ejemplo, si solamente existe un prefijo válido en cada longitud:

- En la primera iteración se generan `k` candidatos.
- En la segunda se generan otros `k`.
- En la tercera se generan otros `k`.
- El proceso continúa hasta alcanzar `n`.

En ese escenario se generan aproximadamente:

\[
k \cdot n
\]

candidatos.

La complejidad temporal dependerá, además, del costo de cada consulta al oráculo y de las operaciones sobre las secuencias.

**Importante:** la complejidad anterior es un análisis condicionado al comportamiento del oráculo. No debe presentarse como una garantía universal de la implementación.

## 5.1. Complejidad espacial

La implementación almacena las secuencias candidatas de cada iteración y genera colecciones intermedias mediante `flatMap` y `map`.

Por tanto, su consumo de memoria depende de la cantidad de candidatos que sobreviven al filtrado.

En el caso favorable de un único prefijo válido por longitud, el almacenamiento es reducido.

En el peor caso, puede almacenar una cantidad exponencial de candidatos.

---

# 6. Consideraciones y limitaciones

1. La solución depende de que el oráculo permita descartar correctamente prefijos inválidos.
2. No utiliza árboles de sufijos ni estructuras de indexación adicionales.
3. Mantiene una colección de candidatos en lugar de trabajar con una sola cadena.
4. La operación `filter` evalúa los candidatos de forma estricta sobre una secuencia normal.
5. El uso de `sc.head` presupone que la colección no está vacía.
6. Si no existe ningún candidato válido durante una iteración, la implementación actual puede producir una excepción al intentar acceder a `sc.head`.
7. La solución todavía no implementa paralelismo: `flatMap`, `map` y `filter` trabajan sobre colecciones secuenciales normales.

---

# 7. Preguntas para la sustentación

**¿Cuál es la principal diferencia entre la solución ingenua y la mejorada?**

La solución ingenua genera y comprueba una cadena completa a la vez. La mejorada mantiene varias cadenas candidatas, las extiende y descarta las que no cumplen con el oráculo.

**¿Por qué se utiliza Seq[Seq[Char]]?**

Porque necesitamos almacenar varias cadenas candidatas simultáneamente, y cada una de ellas está representada por una secuencia de caracteres.

**¿Qué hace flatMap?**

Aplica una transformación a cada candidato y combina todos los resultados en una sola secuencia, evitando mantener una colección anidada adicional.

**¿Qué diferencia existe entre map y flatMap?**

`map` transforma cada elemento conservando la estructura resultante. `flatMap` transforma los elementos y aplana las colecciones obtenidas.

**¿Para qué sirve filter(o)?**

Consulta cada candidato con el oráculo y conserva solamente aquellos que devuelven `true`.

**¿Por qué es mejor descartar los candidatos antes de alcanzar la longitud final?**

Porque evita invertir tiempo y recursos en construir cadenas que ya no pueden convertirse en la solución.

**¿Qué representa k en construir?**

Representa la longitud actual de las cadenas candidatas. Aumenta en uno cada vez que se agrega un carácter.

**¿Por qué se utiliza sc.head?**

Porque al alcanzar la longitud deseada se espera que la colección contenga la cadena reconstruida.

**¿La solución mejorada siempre es más rápida?**

No necesariamente. Su rendimiento depende del comportamiento del oráculo. Si este permite descartar muchos candidatos tempranamente, puede ser mucho más eficiente. Si acepta prácticamente todas las secuencias parciales, la ventaja disminuye y el almacenamiento de colecciones puede incluso introducir sobrecostos.

**¿Esta solución ya es paralela?**

No. Aunque trabaja con varios candidatos, utiliza colecciones secuenciales normales. Procesar varios elementos en una colección no significa que se estén ejecutando simultáneamente.

---

# 8. Conclusión

La solución mejorada introduce una estrategia de reconstrucción basada en la generación y filtrado progresivo de candidatos.

Mediante `flatMap` se generan todas las extensiones posibles de las cadenas actuales, mientras que `filter` utiliza el oráculo para descartar aquellas que no cumplen las condiciones necesarias.

Su principal ventaja es la posibilidad de reducir considerablemente el espacio de búsqueda cuando el oráculo permite reconocer prefijos inválidos.

Esta implementación representa un avance respecto a la solución ingenua y constituye una base para desarrollar las siguientes estrategias de optimización del proyecto.