import scala.io.StdIn.readLine
import scala.util.Try

@main def calculator(): Unit =
  println("🧮 Scala 3 Calculator")
  var continue = true
  while continue do
    println(
      """|
         |Choose an operation:
         |1) Add
         |2) Subtract
         |3) Multiply
         |4) Divide
         |5) Exit
         |""".stripMargin
    )
    readLine("Enter 1-5: ").trim match
      case "1" => compute("+")
      case "2" => compute("-")
      case "3" => compute("*")
      case "4" => compute("/")
      case "5" =>
        println("Bye! 👋")
        continue = false
      case _ =>
        println("Invalid option. Try again.")

def compute(op: String): Unit =
  val a = promptNumber("Enter first number: ")
  val b = promptNumber("Enter second number: ")
  val result =
    op match
      case "+" => a + b
      case "-" => a - b
      case "*" => a * b
      case "/" =>
        if b == 0 then
          println("Error: division by zero.")
          Double.NaN
        else a / b
      case _ => Double.NaN
  if !result.isNaN then
    println(s"Result: $a $op $b = $result")

def promptNumber(prompt: String): Double =
  Iterator
    .continually(readLine(prompt).trim)
    .flatMap(s => Try(s.toDouble).toOption)
    .next()
