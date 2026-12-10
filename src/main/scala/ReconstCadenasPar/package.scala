import common ._
import scala.collection.parallel.CollectionConverters ._
import Oraculo ._
import ArbolSufijos ._

package object ReconstCadenasPar {
  def reconstruirCadenaIngenuoPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    val hallado = new java.util.concurrent.atomic.AtomicBoolean(false)

    // siguiente: idéntico al de la versión secuencial
    def siguiente(seq: Seq[Char]): Option[Seq[Char]] = {
      if (seq.isEmpty) None
      else {
        val ultima = seq.last
        val resto = seq.init
        val idx = alfabeto.indexOf(ultima)
        if (idx < alfabeto.length - 1) Some(resto :+ alfabeto(idx + 1))
        else siguiente(resto).map(_ :+ alfabeto.head)
      }
    }

    // buscarSeq: el buscar secuencial, restringido a un prefijo fijo
    @annotation.tailrec
    def buscarSeq(prefijo: Seq[Char], actual: Seq[Char]): Option[Seq[Char]] = {
      if (hallado.get) None
      else if (o(prefijo ++ actual)) {
        hallado.set(true)
        Some(prefijo ++ actual)
      } else siguiente(actual) match {
        case Some(sig) => buscarSeq(prefijo, sig)
        case None      => None
      }
    }

    // buscarPar: divide por prefijos mientras el subespacio supere el umbral
    def buscarPar(prefijo: Seq[Char], restante: Int): Option[Seq[Char]] =
      if (restante == 0 || math.pow(alfabeto.length, restante) <= umbral)
        buscarSeq(prefijo, Seq.fill(restante)(alfabeto.head))
      else {
        val Seq(a, c, g, t) = alfabeto.map(l => prefijo :+ l)
        val (ra, rc, rg, rt) = parallel(
          buscarPar(a, restante - 1), buscarPar(c, restante - 1),
          buscarPar(g, restante - 1), buscarPar(t, restante - 1))
        ra orElse rc orElse rg orElse rt
      }

    buscarPar(Seq(), n).get
  }


  def reconstruirCadenaMejoradoPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    def extender(sc: Seq[Seq[Char]]): Seq[Seq[Char]] = {
      val candidatas = sc.flatMap { seq =>
        alfabeto.map { c =>
          seq :+ c
        }
      }
      if (sc.size > umbral) candidatas.par.filter(o).seq.toList
      else candidatas.filter(o)
    }

    def construir(k: Int, sc: Seq[Seq[Char]]): Seq[Char] = {
      if (k == n){
        sc.head
      }else {
        val siguienteSC = extender(sc)
        construir(k + 1, siguienteSC)
      }
    }

    construir(0, Seq(Seq.empty[Char]))
  }

  def reconstruirCadenaTurboPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    def construirSC1(): Seq[Seq[Char]] =
      alfabeto.map(c => Seq(c)).filter(o)
    def combinar(sc: Seq[Seq[Char]]): Seq[Seq[Char]] = {
      val candidatas = for {
        s1 <- sc
        s2 <- sc
      } yield s1 ++ s2
      if (sc.size > umbral) candidatas.par.filter(o).seq.toList
      else candidatas.filter(o)
    }

    def iterar(k: Int, sc: Seq[Seq[Char]]): Seq[Char] =
      if (k >= n)
        sc.find(s => s.length == n && o(s))
          .getOrElse(throw new Exception("No se encontro solucion Turbo"))
      else
        iterar(k * 2, combinar(sc))
    iterar(1, construirSC1())
  }

  def filtrarPar(umbral: Int)(sc: Seq[Seq[Char]], k: Int): Seq[Seq[Char]] = {
    val scSet = sc.toSet

    def valida(s: Seq[Char]): Boolean = (0 to k).forall { i =>
      val sub = s.slice(i, i + k)
      sub.length < k || scSet.contains(sub)
    }

    if (sc.size > umbral)
      (for {
        s1 <- sc.par
        s2 <- sc
        s   = s1 ++ s2
        if valida(s)
      } yield s).seq.toList
    else
      for {
        s1 <- sc
        s2 <- sc
        s   = s1 ++ s2
        if valida(s)
      } yield s
  }

  def reconstruirCadenaTurboMejoradoPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    def construirSC1(): Seq[Seq[Char]] =
      alfabeto.map(c => Seq(c)).filter(o)
    def iterar(k: Int, sc: Seq[Seq[Char]]): Seq[Char] =
      if (k >= n)
        sc.find(s => s.length == n && o(s))
          .getOrElse(throw new Exception("No se encontro solucion TurboMejorada"))
      else {
        val candidatos = filtrarPar(umbral)(sc, k)
        val siguiente  =
          if (sc.size > umbral) candidatos.par.filter(o).seq.toList
          else candidatos.filter(o)
        iterar(k * 2, siguiente)
      }
    iterar(1, construirSC1())
  }

  def reconstruirCadenaTurboAceleradaPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    def construirSC1(): Seq[Seq[Char]] =
      alfabeto.map(c => Seq(c)).filter(o)
    def filtrarConTriePar(sc: Seq[Seq[Char]], k: Int): Seq[Seq[Char]] = {
      val trie = arbolDeSufijos(sc)
      def valida(s: Seq[Char]): Boolean = (0 to k).forall { i =>
        val sub = s.slice(i, i + k)
        sub.length < k || pertenece(sub, trie)
      }
      if (sc.size > umbral)
        (for {
          s1 <- sc.par
          s2 <- sc
          s   = s1 ++ s2
          if valida(s)
        } yield s).seq.toList
      else
        for {
          s1 <- sc
          s2 <- sc
          s   = s1 ++ s2
          if valida(s)
        } yield s
    }

    def iterar(k: Int, sc: Seq[Seq[Char]]): Seq[Char] =
      if (k >= n)
        sc.find(s => s.length == n && o(s))
          .getOrElse(throw new Exception("No se encontro solucion TurboAcelerada"))
      else {
        val candidatos = filtrarConTriePar(sc, k)
        val siguiente  =
          if (sc.size > umbral) candidatos.par.filter(o).seq.toList
          else candidatos.filter(o)
        iterar(k * 2, siguiente)
      }
    iterar(1, construirSC1())
  }
}