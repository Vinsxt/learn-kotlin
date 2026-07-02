fun main() {

    val x = 5 // this is an integer by default
    val y: Double = 10.5 // this is to specify the data type
    val decimal = 5.123

    println(x)
    println(y)
    println(decimal)

    println("to include a value of let's say x, use $ sign: $x")
    print("now we learn to read ln: ")

    val input = readln() // this is to read a string by default
    val num = input.toIntOrNull() ?: 0 // typecasting in kotlin. OrNull is like a try catch
    val isEven = num % 2 == 0

    val inputAsInteger = input.toIntOrNull()

    println("you've entered: $num")
    println("num is even: $isEven")

    if (inputAsInteger != null){
        val output = when(inputAsInteger) {
            3 -> "number is three"
            5 -> "number is five"
            in 10..20 -> "number is between 10 and 20"
            else -> "the number is neutral"
        }
        println(output)
    }

    // until 1.03.00 based on Full 2025 Kotlin Crash Course for Beginners - Philipp Lackner
    // Before talking about try catch
}