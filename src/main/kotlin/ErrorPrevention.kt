fun main() {
    val input = readln()

    // throw Exception ("What are you putting into input lol")
    // it's to help you know what causes an error
    // is not required when you are using try catch anyways.

    val inputAsInteger = try {
        input.toInt()
    } catch (e: NumberFormatException) {
        0 // means if code catches an error, value directly turns into 0
    } finally {
        // usually to close some network streams, etc, isn't generally needed
    }
    println(inputAsInteger)

    // last on 1:05:25 about throw exception
}