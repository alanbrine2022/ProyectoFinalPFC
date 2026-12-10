import Oraculo._
import ReconstCadenas._
import ReconstCadenasPar._
import org.scalameter._
import scala.util.Random

val random = new Random()

val costoOraculo = 1

//PRUEBAS PARA LAS VERSIONES PARALELAS
/*Pruebas funcionales Mejorado
def secAlAzar(long: Int, s: Seq[Char]): Seq[Char] =
  if (s.length == long) s
  else secAlAzar(long, alfabeto(random.nextInt(4)) +: s)

//val sec = secAlAzar(8, Seq())
//val o = crearOraculo(1)(sec)
*/
//reconstruirCadenaMejorado(8, o) == reconstruirCadenaMejoradoPar(8)(8, o)
//reconstruirCadenaMejoradoPar(1)(8, o)      // casi siempre paralelo
//reconstruirCadenaMejoradoPar(100000)(8, o) // siempre secuencial

/*val sec = Seq('t','c','a','t','c','g','a','t')
val o = crearOraculo(1)(sec)
println(sec.length)
println(reconstruirCadenaMejorado(sec.length, o))
println(reconstruirCadenaMejoradoPar(8)(sec.length, o))
println(o(Seq('t','c')))   // debe ser true
println(o(Seq('g','g')))   // debe ser false
*/
// Prueba funcional: las tres deben dar la misma cadena
/*val sec = Seq('a', 'c', 'g', 't', 't', 'a')
val o = crearOraculo(costoOraculo)(sec)

reconstruirCadenaIngenuo(sec.length, o)
reconstruirCadenaIngenuoPar(16)(sec.length, o)
reconstruirCadenaIngenuoPar(1)(sec.length, o)

// Prueba con una secuencia aleatoria de longitud 8
val s8 = secAlAzar(8, Seq())
val o8 = crearOraculo(costoOraculo)(s8)
reconstruirCadenaIngenuo(8, o8) == reconstruirCadenaIngenuoPar(64)(8, o8)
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
/*
// ---------- Configuración de ScalaMeter ----------
val cfg = config(
  Key.exec.minWarmupRuns := 2,
  Key.exec.maxWarmupRuns := 4,
  Key.exec.benchRuns := 8
) withWarmer(new Warmer.Default)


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
//imprimirM("Mejorado (M1a)",
  //tablaMejorado(Seq(4, 8, 16, 32), Seq(1, 4, 16, 64), secMejorado))

//imprimirM("Mejorado (M1b)",
//tablaMejorado(Seq(4, 8, 16), Seq(128, 256, 512), secMejorado))

// Tabla 1b: n medianos
//imprimirM("Mejorado (M1c)",
  //tablaMejorado(Seq(64), Seq(1, 4, 16, 64), secMejorado))

//imprimirM("Mejorado (M1d)", tablaMejorado(Seq(32), Seq(128, 256, 512), secMejorado))   // ~2 min
//imprimirM("Mejorado (M1e)", tablaMejorado(Seq(64), Seq(128, 256, 512), secMejorado)) // ~6 min
*/

val sec8 = secMejorado(8)
val o8 = crearOraculo(1)(sec8)

reconstruirCadenaTurbo(8, o8) == reconstruirCadenaTurboPar(8)(8, o8)
reconstruirCadenaTurboPar(1)(8, o8) == sec8
reconstruirCadenaTurboPar(100000)(8, o8) == sec8
