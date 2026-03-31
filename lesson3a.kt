fun main() {
    //for loop is used to execute a block of code a number of times until a condition is met
    for(number in 1.. 10){
        println("The count is: $number")
    }

    println("=========")

    // Create a for loop that prints from 50 t0 65
    for(number in 50..65){
        println("The count is:$number")
    }
   
    println("====")

    //increment by use of steps
    for(x in 20..40 step 2){
        println(x)
    }

    // Below we find the odd numberin the given range
    for(x in 20..40 ){
        if(x % 2 !=0){
            println(x)
        }
    }

    //By use of for loop calculate multiplication table for 5 from 1 to 5
    for (a in 1..5){
        val prod = a * 5
        println("5 * $a = $prod")
    }

    // Create a program that is able to find the factorial of number 5
    val factorial = 1
    for(i in 1..5)
    factorial=factorial*i
    println("Factorial of 5 is $factorial")

}