// Immutable, type-safe processing pipeline for collections.
final case class Processor[A](private val data: List[A]) {

  // filter: returns a NEW Processor[A] without mutating the current one
  def filter(p: A => Boolean): Processor[A] =
    Processor(data.filter(p))

  // map: returns a NEW Processor[B]; keeps type safety across the chain
  def map[B](f: A => B): Processor[B] =
    Processor(data.map(f))

  // reduce: collapses to a single value using an associative function
  // (the tests will only use non-empty inputs; if empty, throw an error)
  def reduce(f: (A, A) => A): A =
    data.reduce(f)

  // materialize current contents as List[A]
  def toList(): List[A] = data
}

object Processor {
  def fromIterable[A](it: Iterable[A]): Processor[A] =
    Processor(it.toList)
}
