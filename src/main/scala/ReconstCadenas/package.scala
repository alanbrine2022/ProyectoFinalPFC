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
  /*
  def reconstruirCadenaTurbo(n:Int, o:Oraculo):Seq[Char] ={
    //recibe la longitud de la secuencia (n, potencia de 2)
  }

  def reconstruirCadenaTurboMejorada(n:Int, o:Oraculo):Seq[Char] ={
    //Usa el filtro para ser más rapido
  }

  def reconstruirCadenaTurboAcelerada(n:Int, o:Oraculo):Seq[Char] ={
    //Usa el filtro y arboles de sufijos
  }*/
}