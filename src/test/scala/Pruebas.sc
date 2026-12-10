import Oraculo._
import ReconstCadenas._
import ReconstCadenasPar.{reconstruirCadenaMejoradoPar, reconstruirCadenaTurboMejoradoPar}
import org.scalameter.{Key, Warmer, config}

import scala.util.Random

val random = new Random()
/*
def secAlAzar(long:Int, s:Seq[Char]): Seq[Char] = {
  //Crea una secuencia de long caracteres del alfabeto,
  // escogidos de forma aleatoria, terminando en s
  if (s.length==long) s
  else {
    val indiceAzar=random.nextInt(4)
    secAlAzar(long,alfabeto(indiceAzar)+:s)
  }
}
*/

val costoOraculo = 1
/*
val sec1=Seq('a', 'c', 'c', 'a')
val sec2 = Seq('a', 'c', 'g', 'c', 'a')
val sec3=secAlAzar(10,Seq())

val or_1=crearOraculo(costoOraculo)(sec1)
val or_2=crearOraculo(costoOraculo)(sec2)
val or_3=crearOraculo(costoOraculo)(sec3)

reconstruirCadenaIngenuo(sec1.length, or_1)
reconstruirCadenaIngenuo(sec2.length, or_2)
reconstruirCadenaIngenuo(sec3.length, or_3)

def secsCortasParaPruebas(n:Int):Seq[Seq[Char]] = for {
  i <- 1 to n
  s = secAlAzar(i,Seq())
} yield s

def secsLargasParaPruebas(n:Int):Seq[Seq[Char]] = for {
  i <- 1 to n
  s = secAlAzar(math.pow(2,i).toInt,Seq())
} yield s

def pruebasIngenuo (ss:Seq[Seq[Char]]) = for {
  s <- ss
  o = crearOraculo(costoOraculo)(s)
} yield (s,reconstruirCadenaIngenuo(s.length,o))



def pruebasMejorado (ss:Seq[Seq[Char]]) = for {
  s <- ss
  o = crearOraculo(costoOraculo)(s)
} yield (s.length, s,reconstruirCadenaMejorado(s.length,o))



def pruebasTurbo (ss:Seq[Seq[Char]]) = for {
  s <- ss
  o = crearOraculo(costoOraculo)(s)
} yield (s.length, s,reconstruirCadenaTurbo(s.length,o))

def pruebasTurboMejorada (ss:Seq[Seq[Char]]) = for {
  s <- ss
  o = crearOraculo(costoOraculo)(s)
} yield (s.length, s,reconstruirCadenaTurboMejorada(s.length,o))



def pruebasTurboAcelerada(ss:Seq[Seq[Char]]) = for {
  s <- ss
  o = crearOraculo(costoOraculo)(s)
} yield (s.length, s,reconstruirCadenaTurboAcelerada(s.length,o))


// Secuencias para pruebas
val ss1_10=secsCortasParaPruebas(10)
val ss1_16=secsCortasParaPruebas(16)
val ss2_1024 = secsLargasParaPruebas(10)
val ss2_2048 = secsLargasParaPruebas(11)
val ss2_4096 = secsLargasParaPruebas(12)
val s1_8 = ss1_10(7)
val s2_8 = ss1_16(7)
val s1_10 = ss1_10.reverse(0)
val s1_11=ss1_16(10)
val s1_12 = ss1_16(11)
val s1_13 = ss1_16(12)
val s1_14 = ss1_16(13)
val s1_15 = ss1_16(14)
val s1_16 = ss1_16(15)
val s1_32 = ss2_1024(4)
val s2_32 = ss2_2048(4)
val s3_32 = ss2_4096(4)
val s1_64 = ss2_1024(5)
val s2_64 = ss2_2048(5)
val s3_64 = ss2_4096(5)
val s1_128 = ss2_1024(6)
val s2_128 = ss2_2048(6)
val s3_128 = ss2_4096(6)
val s1_256 = ss2_1024(7)
val s2_256 = ss2_2048(7)
val s3_256 = ss2_4096(7)
val s1_512 = ss2_1024(8)
val s2_512 = ss2_2048(8)
val s3_512 = ss2_4096(8)
val s1_1024 = ss2_1024(9)
val s2_1024 = ss2_2048(9)
val s3_1024 = ss2_4096(9)
val s1_2048 = ss2_2048(10)
val s2_2048 = ss2_4096(10)
val s1_4096 = ss2_4096(11)


// Pruebas funcionales

// secuencias de longitud 8
reconstruirCadenaIngenuo(s1_8.length, crearOraculo(costoOraculo)(s1_8))
reconstruirCadenaIngenuo(s2_8.length, crearOraculo(costoOraculo)(s2_8))
reconstruirCadenaMejorado(s1_8.length, crearOraculo(costoOraculo)(s1_8))
reconstruirCadenaMejorado(s2_8.length, crearOraculo(costoOraculo)(s2_8))
reconstruirCadenaTurbo(s1_8.length, crearOraculo(costoOraculo)(s1_8))
reconstruirCadenaTurbo(s2_8.length, crearOraculo(costoOraculo)(s2_8))
reconstruirCadenaTurboMejorada(s1_8.length, crearOraculo(costoOraculo)(s1_8))
reconstruirCadenaTurboMejorada(s2_8.length, crearOraculo(costoOraculo)(s2_8))
reconstruirCadenaTurboAcelerada(s1_8.length, crearOraculo(costoOraculo)(s1_8))
reconstruirCadenaTurboAcelerada(s2_8.length, crearOraculo(costoOraculo)(s2_8))
// secuencias de longitud 16
reconstruirCadenaMejorado(s1_16.length, crearOraculo(costoOraculo)(s1_16))
reconstruirCadenaTurbo(s1_16.length, crearOraculo(costoOraculo)(s1_16))
reconstruirCadenaTurboMejorada(s1_16.length, crearOraculo(costoOraculo)(s1_16))
reconstruirCadenaTurboAcelerada(s1_16.length, crearOraculo(costoOraculo)(s1_16))

// secuencias de longitud 32
reconstruirCadenaMejorado(s1_32.length, crearOraculo(costoOraculo)(s1_32))
reconstruirCadenaMejorado(s2_32.length, crearOraculo(costoOraculo)(s2_32))
reconstruirCadenaMejorado(s3_32.length, crearOraculo(costoOraculo)(s3_32))
reconstruirCadenaTurbo(s1_32.length, crearOraculo(costoOraculo)(s1_32))
reconstruirCadenaTurbo(s2_32.length, crearOraculo(costoOraculo)(s2_32))
reconstruirCadenaTurbo(s3_32.length, crearOraculo(costoOraculo)(s3_32))
reconstruirCadenaTurboMejorada(s1_32.length, crearOraculo(costoOraculo)(s1_32))
reconstruirCadenaTurboMejorada(s2_32.length, crearOraculo(costoOraculo)(s2_32))
reconstruirCadenaTurboMejorada(s3_32.length, crearOraculo(costoOraculo)(s3_32))
reconstruirCadenaTurboAcelerada(s1_32.length, crearOraculo(costoOraculo)(s1_32))
reconstruirCadenaTurboAcelerada(s2_32.length, crearOraculo(costoOraculo)(s2_32))
reconstruirCadenaTurboAcelerada(s3_32.length, crearOraculo(costoOraculo)(s3_32))


// secuencias de longitud 64
reconstruirCadenaMejorado(s1_64.length, crearOraculo(costoOraculo)(s1_64))
reconstruirCadenaMejorado(s2_64.length, crearOraculo(costoOraculo)(s2_64))
reconstruirCadenaMejorado(s3_64.length, crearOraculo(costoOraculo)(s3_64))
reconstruirCadenaTurbo(s1_64.length, crearOraculo(costoOraculo)(s1_64))
reconstruirCadenaTurbo(s2_64.length, crearOraculo(costoOraculo)(s2_64))
reconstruirCadenaTurbo(s3_64.length, crearOraculo(costoOraculo)(s3_64))
reconstruirCadenaTurboMejorada(s1_64.length, crearOraculo(costoOraculo)(s1_64))
reconstruirCadenaTurboMejorada(s2_64.length, crearOraculo(costoOraculo)(s2_64))
reconstruirCadenaTurboMejorada(s3_64.length, crearOraculo(costoOraculo)(s3_64))
reconstruirCadenaTurboAcelerada(s1_64.length, crearOraculo(costoOraculo)(s1_64))
reconstruirCadenaTurboAcelerada(s2_64.length, crearOraculo(costoOraculo)(s2_64))
reconstruirCadenaTurboAcelerada(s3_64.length, crearOraculo(costoOraculo)(s3_64))

// secuencias de longitud 128
reconstruirCadenaMejorado(s1_128.length, crearOraculo(costoOraculo)(s1_128))
reconstruirCadenaMejorado(s2_128.length, crearOraculo(costoOraculo)(s2_128))
reconstruirCadenaMejorado(s3_128.length, crearOraculo(costoOraculo)(s3_128))
reconstruirCadenaTurbo(s1_128.length, crearOraculo(costoOraculo)(s1_128))
reconstruirCadenaTurbo(s2_128.length, crearOraculo(costoOraculo)(s2_128))
reconstruirCadenaTurbo(s3_128.length, crearOraculo(costoOraculo)(s3_128))
reconstruirCadenaTurboMejorada(s1_128.length, crearOraculo(costoOraculo)(s1_128))
reconstruirCadenaTurboMejorada(s2_128.length, crearOraculo(costoOraculo)(s2_128))
reconstruirCadenaTurboMejorada(s3_128.length, crearOraculo(costoOraculo)(s3_128))
reconstruirCadenaTurboAcelerada(s1_128.length, crearOraculo(costoOraculo)(s1_128))
reconstruirCadenaTurboAcelerada(s2_128.length, crearOraculo(costoOraculo)(s2_128))
reconstruirCadenaTurboAcelerada(s3_128.length, crearOraculo(costoOraculo)(s3_128))

// secuencias de longitud 256
reconstruirCadenaMejorado(s1_256.length, crearOraculo(costoOraculo)(s1_256))
reconstruirCadenaMejorado(s2_256.length, crearOraculo(costoOraculo)(s2_256))
reconstruirCadenaMejorado(s3_256.length, crearOraculo(costoOraculo)(s3_256))
reconstruirCadenaTurbo(s1_256.length, crearOraculo(costoOraculo)(s1_256))
reconstruirCadenaTurbo(s2_256.length, crearOraculo(costoOraculo)(s2_256))
reconstruirCadenaTurbo(s3_256.length, crearOraculo(costoOraculo)(s3_256))
reconstruirCadenaTurboMejorada(s1_256.length, crearOraculo(costoOraculo)(s1_256))
reconstruirCadenaTurboMejorada(s2_256.length, crearOraculo(costoOraculo)(s2_256))
reconstruirCadenaTurboMejorada(s3_256.length, crearOraculo(costoOraculo)(s3_256))
reconstruirCadenaTurboAcelerada(s1_256.length, crearOraculo(costoOraculo)(s1_256))
reconstruirCadenaTurboAcelerada(s2_256.length, crearOraculo(costoOraculo)(s2_256))
reconstruirCadenaTurboAcelerada(s3_256.length, crearOraculo(costoOraculo)(s3_256))

// secuencias de longitud 512
reconstruirCadenaMejorado(s1_512.length, crearOraculo(costoOraculo)(s1_512))
reconstruirCadenaMejorado(s2_512.length, crearOraculo(costoOraculo)(s2_512))
reconstruirCadenaMejorado(s3_512.length, crearOraculo(costoOraculo)(s3_512))
reconstruirCadenaTurbo(s1_512.length, crearOraculo(costoOraculo)(s1_512))
reconstruirCadenaTurbo(s2_512.length, crearOraculo(costoOraculo)(s2_512))
reconstruirCadenaTurbo(s3_512.length, crearOraculo(costoOraculo)(s3_512))
reconstruirCadenaTurboMejorada(s1_512.length, crearOraculo(costoOraculo)(s1_512))
reconstruirCadenaTurboMejorada(s2_512.length, crearOraculo(costoOraculo)(s2_512))
reconstruirCadenaTurboMejorada(s3_512.length, crearOraculo(costoOraculo)(s3_512))
reconstruirCadenaTurboAcelerada(s1_512.length, crearOraculo(costoOraculo)(s1_512))
reconstruirCadenaTurboAcelerada(s2_512.length, crearOraculo(costoOraculo)(s2_512))
reconstruirCadenaTurboAcelerada(s3_512.length, crearOraculo(costoOraculo)(s3_512))


// secuencias de longitud 1024
reconstruirCadenaMejorado(s1_1024.length, crearOraculo(costoOraculo)(s1_1024))
reconstruirCadenaMejorado(s2_1024.length, crearOraculo(costoOraculo)(s2_1024))
reconstruirCadenaMejorado(s3_1024.length, crearOraculo(costoOraculo)(s3_1024))
reconstruirCadenaTurbo(s1_1024.length, crearOraculo(costoOraculo)(s1_1024))
reconstruirCadenaTurbo(s2_1024.length, crearOraculo(costoOraculo)(s2_1024))
reconstruirCadenaTurbo(s3_1024.length, crearOraculo(costoOraculo)(s3_1024))
reconstruirCadenaTurboMejorada(s1_1024.length, crearOraculo(costoOraculo)(s1_1024))
reconstruirCadenaTurboMejorada(s2_1024.length, crearOraculo(costoOraculo)(s2_1024))
reconstruirCadenaTurboMejorada(s3_1024.length, crearOraculo(costoOraculo)(s3_1024))
reconstruirCadenaTurboAcelerada(s1_1024.length, crearOraculo(costoOraculo)(s1_1024))
reconstruirCadenaTurboAcelerada(s2_1024.length, crearOraculo(costoOraculo)(s2_1024))
reconstruirCadenaTurboAcelerada(s3_1024.length, crearOraculo(costoOraculo)(s3_1024))

// Pruebas por lotes

pruebasIngenuo(ss1_10)
pruebasIngenuo(ss1_16.slice(0,10))
pruebasIngenuo(ss1_16.slice(0,11))
pruebasIngenuo(ss1_16.slice(0,12))
pruebasIngenuo(ss1_16.slice(0,13))
pruebasIngenuo(ss1_16.slice(0,14))
pruebasIngenuo(ss1_16.slice(0,15))
pruebasIngenuo(ss1_16)

// con n=13 casi no puede, con n= 14, no pudo


pruebasMejorado(ss1_10)
pruebasMejorado(ss1_16.slice(0,10))
pruebasMejorado(ss1_16.slice(0,11))
pruebasMejorado(ss1_16.slice(0,12))
pruebasMejorado(ss1_16.slice(0,13))
pruebasMejorado(ss1_16.slice(0,14))
pruebasMejorado(ss1_16.slice(0,15))
pruebasMejorado(ss1_16)
pruebasMejorado(ss2_1024)
pruebasMejorado(ss2_2048)
pruebasMejorado(ss2_4096)
// con n=2^11  pudo, con n= 2^12, no pudo

pruebasTurbo(ss1_10)
pruebasTurbo(ss1_16.slice(0,10))
pruebasTurbo(ss1_16.slice(0,11))
pruebasTurbo(ss1_16.slice(0,12))
pruebasTurbo(ss1_16.slice(0,13))
pruebasTurbo(ss1_16.slice(0,14))
pruebasTurbo(ss1_16.slice(0,15))
pruebasTurbo(ss1_16)
pruebasTurbo(ss2_1024)
pruebasTurbo(ss2_2048)
pruebasTurbo(ss2_4096)

pruebasTurboMejorada(ss1_10)
pruebasTurboMejorada(ss1_16.slice(0,10))
pruebasTurboMejorada(ss1_16.slice(0,11))
pruebasTurboMejorada(ss1_16.slice(0,12))
pruebasTurboMejorada(ss1_16.slice(0,13))
pruebasTurboMejorada(ss1_16.slice(0,14))
pruebasTurboMejorada(ss1_16.slice(0,15))
pruebasTurboMejorada(ss1_16)
pruebasTurboMejorada(ss2_1024)
pruebasTurboMejorada(ss2_2048)
pruebasTurboMejorada(ss2_4096)

pruebasTurboAcelerada(ss1_10)
pruebasTurboAcelerada(ss1_16.slice(0,10))
pruebasTurboAcelerada(ss1_16.slice(0,11))
pruebasTurboAcelerada(ss1_16.slice(0,12))
pruebasTurboAcelerada(ss1_16.slice(0,13))
pruebasTurboAcelerada(ss1_16.slice(0,14))
pruebasTurboAcelerada(ss1_16.slice(0,15))
pruebasTurboAcelerada(ss1_16)
pruebasTurboAcelerada(ss2_1024)
pruebasTurboAcelerada(ss2_2048)
pruebasTurboAcelerada(ss2_4096)
*/
/*
//Pruebas con ScalaMeter para reconstruirCadenaIngenuo
// ---------- Generadores de cadenas secretas ----------
def peorCaso(n: Int): Seq[Char] =
  for (_ <- 0 until n) yield 't'

def mejorCaso(n: Int): Seq[Char] =
  for (_ <- 0 until n) yield 'a'

def secPrefijo(n: Int, inicial: Char): Seq[Char] = {
  val r = new Random(2024L)
  val resto = for (_ <- 1 until 8) yield alfabeto(r.nextInt(alfabeto.length))
  (inicial +: resto).take(n)
}

def conPrefijo(c: Char): Int => Seq[Char] = n => secPrefijo(n, c)
 */
// ---------- Configuración de ScalaMeter ----------
val cfg = config(
  Key.exec.minWarmupRuns := 2,
  Key.exec.maxWarmupRuns := 4,
  Key.exec.benchRuns := 8
) withWarmer(new Warmer.Default)
/*
def medirSeq(n: Int, o: Oraculo) =
  cfg measure { reconstruirCadenaIngenuo(n, o) }

def medirPar(umbral: Int, n: Int, o: Oraculo) =
  cfg measure { reconstruirCadenaIngenuoPar(umbral)(n, o) }

// Genera las filas con for: la secuencial se mide una vez por n,
// y la paralela una vez por cada umbral
def tablaIngenuo(ns: Seq[Int], umbrales: Seq[Int], gen: Int => Seq[Char]) = for {
  n      <- ns
  o      = crearOraculo(costoOraculo)(gen(n))
  tSeq   = medirSeq(n, o).value
  umbral <- umbrales
  tPar   = medirPar(umbral, n, o).value
} yield (n, umbral, tSeq, tPar, tSeq / tPar)

def imprimir(titulo: String, filas: Seq[(Int, Int, Double, Double, Double)]): Unit = {
  println(s"\n=== $titulo ===")
  println("| n | umbral | seq (ms) | par (ms) | speedup |")
  println("|---|--------|----------|----------|---------|")
  filas.foreach { case (n, u, ts, tp, sp) =>
    println(f"| $n%d | $u%d | $ts%.1f | $tp%.1f | $sp%.2f |")
  }
}
//Se imprimen las cadenas utilizadas:
for (n <- Seq(4, 5, 6, 7, 8))
  println(s"n=$n: peor=${peorCaso(n).mkString} mejor=${mejorCaso(n).mkString}")
/*
for {
  c <- Seq('a', 'c', 'g', 't')
  n <- Seq(4, 5, 6, 7)
} println(s"inicial=$c n=$n: ${secPrefijo(n, c).mkString}")
*/

// ---------- Dejar descomentada UNA sola por ejecución ----------

// Peor caso
//imprimir("Ingenuo, peor caso",
  //tablaIngenuo(Seq(4, 5, 6), Seq(4, 64, 1024), peorCaso))

// Mejor caso
 //imprimir("Ingenuo, mejor caso ",
   //tablaIngenuo(Seq(4, 5, 6), Seq(4, 64, 1024), mejorCaso))

// Aleatoria con prefijo c
//imprimir("Ingenuo, aleatoria c",
  //tablaIngenuo(Seq(4, 5, 6), Seq(4, 64, 1024), conPrefijo('c')))

// Aleatoria con prefijo a
//imprimir("Ingenuo, aleatoria a",
//tablaIngenuo(Seq(4, 5, 6), Seq(4, 64, 1024), conPrefijo('a')))

// Aleatoria con prefijo g
//imprimir("Ingenuo, aleatoria g",
//tablaIngenuo(Seq(4, 5, 6), Seq(4, 64, 1024), conPrefijo('g')))

// Aleatoria con prefijo g
//imprimir("Ingenuo, aleatoria t",
//tablaIngenuo(Seq(4, 5, 6), Seq(4, 64, 1024), conPrefijo('g')))
*/
//Pruebas con ScalaMeter para reconstruirCadenaMejoradoPar
// ---------- Generadores de cadenas secretas ----------
def secMejorado(n: Int): Seq[Char] = {
  val r = new Random(n * 7919L + 12345L)
  r.nextInt(4)                                   // descarta el primer valor
  for (_ <- 0 until n) yield alfabeto(r.nextInt(alfabeto.length))
}
/*
//Se imprimen las cadenas generadas:
for (n <- Seq( 4, 8, 16, 32, 64))
  println(s"n=$n: ${secMejorado(n).mkString}")

//Mediciones y tabla:
def medirSeqM(n: Int, o: Oraculo) =
  cfg measure { reconstruirCadenaMejorado(n, o) }

def medirParM(umbral: Int, n: Int, o: Oraculo) =
  cfg measure { reconstruirCadenaMejoradoPar(umbral)(n, o) }

def tablaMejorado(ns: Seq[Int], umbrales: Seq[Int], gen: Int => Seq[Char]) = for {
  n      <- ns
  s      = gen(n)
  o      = crearOraculo(costoOraculo)(s)
  tSeq   = medirSeqM(n, o).value
  umbral <- umbrales
  tPar   = medirParM(umbral, n, o).value
} yield (n, s.mkString, umbral, tSeq, tPar, tSeq / tPar)

def imprimirM(titulo: String, filas: Seq[(Int, String, Int, Double, Double, Double)]): Unit = {
  println(s"\n=== $titulo ===")
  println("| n | umbral | seq (ms) | par (ms) | speedup |")
  println("|---|--------|----------|----------|---------|")
  filas.foreach { case (n, _, u, ts, tp, sp) =>
    println(f"| $n%d | $u%d | $ts%.1f | $tp%.1f | $sp%.2f |")
  }
}

// ---------- Dejar descomentada UNA sola por ejecución ----------
// Tabla 1a: n pequeños
imprimirM("Mejorado (M1a)",
  tablaMejorado(Seq(4, 8, 16, 32), Seq(1, 4, 16, 64), secMejorado))

//imprimirM("Mejorado (M1b)",
//tablaMejorado(Seq(4, 8, 16), Seq(128, 256, 512), secMejorado))

// Tabla 1b: n medianos
//imprimirM("Mejorado (M1c)",
//tablaMejorado(Seq(64), Seq(1, 4, 16, 64), secMejorado))

//imprimirM("Mejorado (M1d)", tablaMejorado(Seq(32), Seq(128, 256, 512), secMejorado))   // ~2 min
//imprimirM("Mejorado (M1e)", tablaMejorado(Seq(64), Seq(128, 256, 512), secMejorado)) // ~6 min
*/
// =====================================================================
// GENERACIÓN DE DATOS PARA TURBO, TURBOMEJORADA Y TURBOACELERADA
// =====================================================================
type Fila = (Int, Int, Double, Double, Double)

// (2) Filas de la tabla: for que recorre n y umbral.
//     - n debe ser potencia de 2 (exigencia de las versiones Turbo).
//     - Para cada n se crea UN oráculo y se mide UNA vez la secuencial
//       (no depende del umbral).
//     - Para cada umbral se mide la paralela sobre el MISMO oráculo.
//     - Cada fila: (n, umbral, t_seq ms, t_par ms, speedup = t_seq / t_par).
def tablaTurbo(
                seqF: (Int, Oraculo) => Seq[Char],
                parF: Int => (Int, Oraculo) => Seq[Char],
                ns: Seq[Int], umbrales: Seq[Int]): Seq[Fila] = for {
  n      <- ns
  o      = crearOraculo(costoOraculo)(secMejorado(n))
  tSeq   = (cfg measure { seqF(n, o) }).value
  umbral <- umbrales
  tPar   = (cfg measure { parF(umbral)(n, o) }).value
} yield (n, umbral, tSeq, tPar, tSeq / tPar)

def imprimirT(titulo: String, filas: Seq[Fila]): Unit = {
  println(s"\n=== $titulo ===")
  println("| n | umbral | seq (ms) | par (ms) | speedup |")
  println("|---|--------|----------|----------|---------|")
  filas.foreach { case (n, u, ts, tp, sp) =>
    println(f"| $n%d | $u%d | $ts%.1f | $tp%.1f | $sp%.2f |")
  }
}

// Cadenas usadas (se imprimen para dejar constancia en el informe)
for (n <- Seq(8, 16, 32, 64)) println(s"n=$n: ${secMejorado(n).mkString}")

// Turbo
//imprimirT("Turbo (T1)",
//tablaTurbo(reconstruirCadenaTurbo, reconstruirCadenaTurboPar _, Seq(8, 16), Seq(1, 4, 16, 64)))

// TurboMejorada
//imprimirT("TurboMejorada (TM1)",
//tablaTurbo(reconstruirCadenaTurboMejorada, reconstruirCadenaTurboMejoradoPar _, Seq(8, 16), Seq(1, 4, 16, 64)))

// TurboAcelerada
//imprimirT("TurboAcelerada (TA1)",
//tablaTurbo(reconstruirCadenaTurboAcelerada, reconstruirCadenaTurboAceleradaPar _, Seq(8, 16), Seq(1, 4, 16, 64)))

// Después, n mayores (una tanda por n):
//imprimirT("Turbo (T2)", tablaTurbo(reconstruirCadenaTurbo, reconstruirCadenaTurboPar _, Seq(32), Seq(1, 4, 16, 64)))

// ---------- n = 32: las dos rápidas ----------
// TM2
imprimirT("TurboMejorada (TM2)",
  tablaTurbo(reconstruirCadenaTurboMejorada, reconstruirCadenaTurboMejoradoPar _, Seq(32), Seq(1, 4, 16)))

// TA2
//imprimirT("TurboAcelerada (TA2)",
//tablaTurbo(reconstruirCadenaTurboAcelerada, reconstruirCadenaTurboAceleradaPar _, Seq(32), Seq(1, 4, 16)))

// ---------- n = 32: Turbo----------
// T2 (tiempo incierto: mide primero solo Seq(1))
//imprimirT("Turbo (T2)",
//tablaTurbo(reconstruirCadenaTurbo, reconstruirCadenaTurboPar _, Seq(32), Seq(1, 4)))

// ---------- n = 16: umbrales intermedios (dónde se apaga el paralelismo) ----------
// TU1 (~1 min cada una)
// imprimirT("Turbo (TU1)",
//   tablaTurbo(reconstruirCadenaTurbo, reconstruirCadenaTurboPar _, Seq(16), Seq(2, 8)))
// imprimirT("TurboMejorada (TU2)",
//   tablaTurbo(reconstruirCadenaTurboMejorada, reconstruirCadenaTurboMejoradoPar _, Seq(16), Seq(2, 8)))
// imprimirT("TurboAcelerada (TU3)",
//   tablaTurbo(reconstruirCadenaTurboAcelerada, reconstruirCadenaTurboAceleradaPar _, Seq(16), Seq(2, 8)))

// ---------- n = 64 ----------
// imprimirT("TurboMejorada (TM3)",
//   tablaTurbo(reconstruirCadenaTurboMejorada, reconstruirCadenaTurboMejoradoPar _, Seq(64), Seq(1, 4)))
