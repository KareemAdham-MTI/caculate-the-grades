fun main() { //made by kareem adham helmy ahmed
    println("Hello student")
    println("---------------------")
    var x: Int

    do {
            print("enter your grade")
       x = readLine()!!.toInt()
        if (x !in 0..100) {
            println("Invalid number, try again")
        }
    }while (x !in 0..100)
        when (x) {
            in 90..100 -> println("A")
            in 80..89 -> println("B")
            in 70..79 -> println("C")
            in 60..69 -> println("D")
            in 50..59 -> println("E")
            in 40..49 -> println("F")
        }

}