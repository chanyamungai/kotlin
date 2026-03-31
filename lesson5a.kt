class Person{
    //Attributes/xtics/properties of a person
    var names = "James"
    var age = 45

    // Behaviours/actions/doables
    fun walk() {
        println("The person can walk")
    }

    fun speak(){
        println("The person can speak")
    }
}

fun main() {
    //Objects is a real world thing 
    //An object is intanciated/created from class
    //For us tobe able to acces the properties/behaviours of a class we require to have an object

    //below we create an object 
    var myObject = Person()
    
    //Below we use the dot separator to access either the function or the properties

    myObject.walk()

    println("The age of the person is:" + myObject.age)
}