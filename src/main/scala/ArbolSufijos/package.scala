package object ArbolSufijos{
  abstract class Trie
  case class Nodo (car:Char, marcada:Boolean, hijos: List[Trie]) extends Trie
  case class Hoja (car: Char, marcada:Boolean) extends Trie

  def raiz(t: Trie):Char ={
    t match {
      case Nodo(c,_,_) => c
      case Hoja(c,_) => c
    }
  }

  def cabezas(t: Trie): Seq[Char] = {
    t match {
      case Nodo(_, _, lt) => lt.map(t => raiz(t))
      case Hoja(c, _) => Seq[Char](c)
    }
  }

  def pertenece(s: Seq[Char], t: Trie): Boolean = {
    s match {
      case Seq() =>
        t match {
          case Nodo(_, marcada, _) => marcada
          case Hoja(_, marcada) => marcada
        }
      case c +: rest =>
        t match {
          case Nodo(_, _, lt) =>
            lt.find(h => raiz(h) == c) match {
              case Some(hijo) => pertenece(rest, hijo)
              case None => false
            }
          case Hoja(_, _) => false
        }
    }
  }

  def adicionar(s: Seq[Char], t: Trie): Trie = {
    def crearRama(c: Char, rest: Seq[Char]): Trie = {
      rest match {
        case Seq() => Hoja(c, true)
        case x +: xs => Nodo(c, false, List(crearRama(x, xs)))
      }
    }

    s match {
      case Seq() =>
        t match {
          case Nodo(carT, _, lt) => Nodo(carT, true, lt)
          case Hoja(carT, _) => Hoja(carT, true)
        }
      case c +: rest =>
        t match {
          case Hoja(carT, marcT) =>
            Nodo(carT, marcT, List(crearRama(c, rest)))
          case Nodo(carT, marcT, lt) =>
            if (cabezas(t).contains(c))
              Nodo(carT, marcT, lt.map(h => if (raiz(h) == c) adicionar(rest, h) else h))
            else
              Nodo(carT, marcT, lt :+ crearRama(c, rest))
        }
    }
  }

  def arbolDeSufijos(ss: Seq[Seq[Char]]): Trie = {
    val sufijos = for {
      s <- ss
      i <- 0 until s.length
    } yield s.drop(i)

    sufijos.foldLeft[Trie](Nodo(' ', false, List()))((trieAcc, suf) => adicionar(suf, trieAcc))
  }
}