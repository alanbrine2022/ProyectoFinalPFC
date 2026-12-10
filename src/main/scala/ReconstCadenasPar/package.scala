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

  /*def reconstruirCadenaTurboMejoradoPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    Seq['a']
  }

  def reconstruirCadenaTurboAceleradaPar(umbral:Int)(n:Int, o:Oraculo):Seq[Char]= {
    Seq['a']
  }*/
}