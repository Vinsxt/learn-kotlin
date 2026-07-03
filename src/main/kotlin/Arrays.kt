fun main(){
    val favoriteNumbers = intArrayOf(1, 2, 3, 4, 5)
    println("Printing index 0: ${favoriteNumbers[0]}")
    println(favoriteNumbers.contentToString()) // .contentToString is needed to convert primitive data types

    println()
    // or just use lists:
    val listofNumbers = listOf<Int>(6, 7, 8, 9, 10)
    println("Printing index 0 of list: ${listofNumbers[0]}")
    println(listofNumbers)


    print("Enter a number to print from listofNumbers' list: ")
    val input = readln()
    val inputAsInteger = input.toIntOrNull()

    if (inputAsInteger != null && inputAsInteger < listofNumbers.size){
        println(listofNumbers[inputAsInteger])
    }
}