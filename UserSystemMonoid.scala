// Generic Monoid type class
trait Monoid[A] {
  def empty: A
  def combine(x: A, y: A): A
}

// Monoid instance for UserSystem: immutable union, right-biased on id conflicts.
// Laws: see discussion at bottom of file.
object UserSystemMonoid extends Monoid[UserSystem] {
  override val empty: UserSystem = UserSystem()

  override def combine(x: UserSystem, y: UserSystem): UserSystem = {
    // Right-biased union on conflicting ids (keep y's value)
    val merged: Map[Int, User] = x.getAllUsers ++ y.getAllUsers
    UserSystem(merged)
  }
}

/*
Open questions — answers (in English)

A. Why provide the monoid via a separate object instead of inheritance?
   - Separation of concerns: the algebra (combination rule) is orthogonal to the data model.
   - Extensibility: we can define multiple combination strategies without changing UserSystem.
   - Testability & reuse: type class style (like a Monoid instance) composes better and avoids
     tight coupling and subclassing pitfalls (e.g., fragile base class, constructor constraints).
   - Immutability: keeps UserSystem a simple data carrier; behavior is injected by type classes.

B. What are the two Monoid laws?
   - Left/Right Identity: combine(empty, a) == a and combine(a, empty) == a for all a.
   - Associativity: combine(a, combine(b, c)) == combine(combine(a, b), c) for all a,b,c.

C. How do these mathematical laws help in software?
   - Predictability & refactoring safety: reordering or grouping combinations does not change results.
   - Parallelism & batching: chunks can be combined independently and then merged reliably.
   - Composability: APIs can accept a Monoid and work uniformly over many types (generic code).
*/
