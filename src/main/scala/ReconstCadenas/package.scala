import ArbolSufijos ._
import Oraculo ._

package object ReconstCadenas {
  def reconstruirCadenaIngenuo(n:Int, o:Oraculo):Seq[Char] ={
    def siguiente(seq: Seq[Char]): Option[Seq[Char]] = {
      if(seq.isEmpty) None
      else{
        val ultima = seq.last
        val resto = seq.init

        val idx = alfabeto.indexOf(ultima)
        if(idx < alfabeto.length -1){
          Some(resto :+ alfabeto(idx + 1))
        }else{
          siguiente(resto).map(_ :+ alfabeto.head)
        }
      }
    }
    def buscar(actual: Seq[Char]): Seq[Char] = {
      if(o(actual)) actual
      else{
        siguiente(actual) match {
          case Some(sig) => buscar(sig)
          case None => throw new Exception("No se encontro solucion")
        }
      }
    }
    val primera = Seq.fill(n)(alfabeto.head)
    buscar(primera)
  }
  
  def reconstruirCadenaMejorado(n:Int, o:Oraculo):Seq[Char] ={
    def extender(sc: Seq[Seq[Char]]): Seq[Seq[Char]] = {
      sc.flatMap { seq =>
        alfabeto.map { c => 
          seq :+ c
        }
      }.filter(o)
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

  def reconstruirCadenaTurbo(n: Int, o: Oraculo): Seq[Char] = {
    def construirSC1(): Seq[Seq[Char]] =
      alfabeto.map(c => Seq(c)).filter(o)
    def combinar(sc: Seq[Seq[Char]]): Seq[Seq[Char]] =
      for {
        s1 <- sc
        s2 <- sc
        s   = s1 ++ s2
        if o(s)
      } yield s
    def iterar(k: Int, sc: Seq[Seq[Char]]): Seq[Char] =
      if (k >= n)
        sc.find(s => s.length == n && o(s))
          .getOrElse(throw new Exception("No se encontro solucion Turbo"))
      else
        iterar(k * 2, combinar(sc))
    iterar(1, construirSC1())
  }

  def filtrar(sc: Seq[Seq[Char]], k: Int): Seq[Seq[Char]] = {
    val scSet = sc.toSet
    for {
      s1 <- sc
      s2 <- sc
      s   = s1 ++ s2
      if (0 to k).forall { i =>
        val sub = s.slice(i, i + k)
        sub.length < k || scSet.contains(sub)
      }
    } yield s
  }

  def reconstruirCadenaTurboMejorada(n: Int, o: Oraculo): Seq[Char] = {
    def construirSC1(): Seq[Seq[Char]] =
      alfabeto.map(c => Seq(c)).filter(o)
    def iterar(k: Int, sc: Seq[Seq[Char]]): Seq[Char] =
      if (k >= n)
        sc.find(s => s.length == n && o(s))
          .getOrElse(throw new Exception("No se encontro solucion TurboMejorada"))
      else {
        val candidatos = filtrar(sc, k)
        val siguiente  = candidatos.filter(o)
        iterar(k * 2, siguiente)
      }
    iterar(1, construirSC1())
  }

  def reconstruirCadenaTurboAcelerada(n: Int, o: Oraculo): Seq[Char] = {
    def construirSC1(): Seq[Seq[Char]] =
      alfabeto.map(c => Seq(c)).filter(o)
    def filtrarConTrie(sc: Seq[Seq[Char]], k: Int): Seq[Seq[Char]] = {
      val trie = arbolDeSufijos(sc)
      for {
        s1 <- sc
        s2 <- sc
        s   = s1 ++ s2
        if (0 to k).forall { i =>
          val sub = s.slice(i, i + k)
          sub.length < k || pertenece(sub, trie)
        }
      } yield s
    }
    def iterar(k: Int, sc: Seq[Seq[Char]]): Seq[Char] =
      if (k >= n)
        sc.find(s => s.length == n && o(s))
          .getOrElse(throw new Exception("No se encontro solucion TurboAcelerada"))
      else {
        val candidatos = filtrarConTrie(sc, k)
        val siguiente  = candidatos.filter(o)
        iterar(k * 2, siguiente)
      }
    iterar(1, construirSC1())
  }
}