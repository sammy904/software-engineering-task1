package com.example.a1stactivity.ui.theme

fun displayList(){
    val numbers : List<String> = listOf("one", "two", "three", "four")

    println("Number of elements: ${numbers.size}")
    println("third elements: ${numbers.get(2)}")
    println("Fourth elements: ${numbers[3]}")
    println("Index of element\"two\" ${numbers.indexOf("two")}")
}

fun main (){
    // Immutable List
    val lst = listOf("one", "two", "three")
    println("mutable list")
    for(i in lst.indices){
        println(lst[1])
    }
    println()
    // mutable list
    val mutableLst = mutableListOf("one", "two", "three")
    mutableLst.add("Four")
    println("Immutable list")
    for(i in mutableLst.indices){
        println(mutableLst[i])
    }
}

fun set(){
    val numbers = setOf(1, 2, 3, 4)
    for(elements in numbers){
        println(elements)
    }
    val numbersBackwords = setOf(4, 3, 2, 1)
    println("The sets are equal: ${numbers == numbersBackwords}")
}

fun map(){
    val countriesCapitals = mapOf(
        "Nepal" to "Kathmandu"
        "China" to "Beijing"
        "India" to "New Delhi"
    )

    println("All keys : ${countriesCapitals.keys}")
    println("All values : ${countriesCapitals.values}")

    println("capital of Nepal is : ${countriesCapitals["Nepal"]}")
}
fun marks(){
    val studentMarks = mapOf(
        "ram" to 45,
        "shyam" to 45,
        "hari" to 45,
        "gita" to 45,
    )
    println("Enter student name: ")
    val input: String = readln().lowercase()
    println(studentMarks[input])

    val studentMarks = mutablemapOf(
        "ram" to 45,
        "shyam" to 45,
        "hari" to 45,
        "gita" to 45,
    )
    studentMarks["ram"] = 60
    studentMarks.put("sabin", 80)
    println("Enter student name: ")
    val input: String = readln().lowercase()
    println(studentMarks[input])
}

fun main() {

    // Creating dictionary with mapOf()
    val dictionary = mapOf(
        "apple" to "A fruit that is typically red, green, or yellow and sweet in taste.",
        "computer" to "An electronic device that processes data and performs calculations.",
        "kotlin" to "A modern programming language used to develop Android applications.",
        "car" to "A road vehicle with an engine and four wheels used for transporting people."
    )

    print("Enter a word: ")
    val userInput = readLine()?.lowercase() // convert input to lowercase

    if (userInput != null && dictionary.containsKey(userInput)) {
        println("Meaning: ${dictionary[userInput]}")
    } else {
        println("Sorry, word not found in dictionary.")
    }
}

fun show(a: Int, b: Int): Unit {
    println("You entered $a and $b")
}

fun add(a: Int, b: Int): Int{
    var sum = 0
    sum = a+b
    return sum
}

fun findMinimumNumber(a: Int, b: Int): Int {
    var minimum = 0
    if (a>b) {
        minimum = b

    }else{
        minimum = a
    }
    return minimum
    println("Enter first number : ")
    var a: Int = readln()!!.toInt();
    println("Enter second number : ")
    var b: Int = readln()!!.toInt();
    show(a, b)
    var sum = add(a, b)
    println("Sum of the two entered number is $sum")
    var minimum = findMinimumNumber(a, b)
    println("And the smallest between $a and $b is $minimum")


}



