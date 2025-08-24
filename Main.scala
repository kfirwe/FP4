object Main {
  def main(args: Array[String]): Unit = {
    val sys1 = UserSystem()
    val sys2 = sys1.addUser(User(1,"Alice","alice@example.com","admin"))
    val sys3 = sys2.addUser(User(2,"Bob","bob@example.com","user"))
    val sys4 = sys3.updateUser(User(2,"Bobby","bob@example.com","user"))
    val maybeUser = sys4.findUser(2)
    println(maybeUser)   // should print Some(User(2,Bobby,...))
    val sys5 = sys4.removeUser(1)
    println(sys5.getAllUsers) // should not contain Alice

    // Processor example
    val p = Processor.fromIterable(sys4.getAllUsers.values)
    val adminsUpper = p.filter(_.role=="admin").map(u=>u.copy(name=u.name.toUpperCase)).toList()
    println(adminsUpper)
    val totalIdSum = p.map(_.id).reduce(_+_)
    println(totalIdSum)
  }
}
