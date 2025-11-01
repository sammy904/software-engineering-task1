package com.example.a1stactivity

fun main(){
    print("hello")
    println("world")

//  string name = "sandis"

    var name : String = "sandis"
    val age : Int = 18
    val terms : Boolean = false
    val weight : Double = 0.0


    print("my name is " + name +"and age is "+ age )
    print("my name is $name and age is $age")
    print("my name is ${name.uppercase()} and age is $age")

    var age1 = arrayOf(10,20,30)
    age1[2] = 50
    println(age1[3])

    var name1 = ArrayList<String>()
    var name2 = arrayListOf<String>("hari", "ram", "shyam")

    fun calculate(a:Int, b:Int) : Int{
        return a+b
    }
    fun login(usernam:String, password:String) : Unit{
        println("login success")
    }
}