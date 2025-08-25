object Main {
  def main(args: Array[String]): Unit = {
    println("=== UserSystem Tests ===")
    
    // Basic UserSystem functionality
    val sys1 = UserSystem()
    val sys2 = sys1.addUser(User(1,"Alice","alice@example.com","admin"))
    val sys3 = sys2.addUser(User(2,"Bob","bob@example.com","user"))
    val sys4 = sys3.updateUser(User(2,"Bobby","bob@example.com","user"))
    val maybeUser = sys4.findUser(2)
    println(s"Found user: $maybeUser")   // should print Some(User(2,Bobby,...))
    
    val sys5 = sys4.removeUser(1)
    println(s"Users after removing Alice: ${sys5.getAllUsers}") // should not contain Alice
    
    // Test edge cases
    println("\n=== Edge Case Tests ===")
    val sysEmpty = UserSystem()
    println(s"Find user in empty system: ${sysEmpty.findUser(999)}") // None
    
    val sysWithDupe = sys2.addUser(User(1,"Alice2","alice2@example.com","user")) // duplicate id
    println(s"Add duplicate user (should not change): ${sysWithDupe.getAllUsers.size == sys2.getAllUsers.size}")
    
    val sysUpdateNonExistent = sys2.updateUser(User(999,"Ghost","ghost@example.com","user"))
    println(s"Update non-existent user (should not change): ${sysUpdateNonExistent.getAllUsers.size == sys2.getAllUsers.size}")

    // Processor tests
    println("\n=== Processor Tests ===")
    val p = Processor.fromIterable(sys4.getAllUsers.values)
    val adminsUpper = p.filter(_.role=="admin").map(u=>u.copy(name=u.name.toUpperCase)).toList()
    println(s"Admins in uppercase: $adminsUpper")
    
    val totalIdSum = p.map(_.id).reduce(_+_)
    println(s"Total ID sum: $totalIdSum")
    
    // Test empty processor edge case
    val emptyProcessor = Processor.fromIterable(List.empty[User])
    println(s"Empty processor toList: ${emptyProcessor.toList()}")
    
    // Monoid tests
    println("\n=== Monoid Tests ===")
    val monoid = UserSystemMonoid
    val sys6 = UserSystem().addUser(User(3,"Charlie","charlie@example.com","guest"))
    val sys7 = UserSystem().addUser(User(4,"David","david@example.com","user"))
    val combined = monoid.combine(sys6, sys7)
    println(s"Combined systems: ${combined.getAllUsers}")
    
    // Test monoid laws
    val empty = monoid.empty
    val testSys = sys2
    println(s"Left identity law: ${monoid.combine(empty, testSys).getAllUsers == testSys.getAllUsers}")
    println(s"Right identity law: ${monoid.combine(testSys, empty).getAllUsers == testSys.getAllUsers}")
    
    // Right-biased test (conflicting IDs)
    val sysA = UserSystem().addUser(User(5,"Original","orig@example.com","user"))
    val sysB = UserSystem().addUser(User(5,"Updated","updated@example.com","admin"))
    val merged = monoid.combine(sysA, sysB)
    println(s"Right-biased merge (should keep 'Updated'): ${merged.findUser(5)}")
    
    println("\n=== All Tests Complete ===")
  }
}
