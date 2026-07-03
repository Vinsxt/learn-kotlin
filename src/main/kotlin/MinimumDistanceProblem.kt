

fun minimumDistances(a: Array<Int>): Int {
    // Write your code here

    var shortestDistance = Integer.MAX_VALUE

    var lastSeen = hashMapOf<Int, Int>()

    // Map[KEY] = VALUE
    for ((i, num) in a.withIndex()) {
        if (lastSeen.containsKey(num)){
            val prevIndex = lastSeen[num]!!
            var temp = i - prevIndex

            if (temp < shortestDistance){
                shortestDistance = temp
            }
        }

        lastSeen[num] = i
    }
    return if (shortestDistance == Integer.MAX_VALUE) -1 else shortestDistance
}

fun main(){
    val a = arrayOf(7, 1, 3, 4, 1, 7)
    val result = minimumDistances(a)
    println(result)
}