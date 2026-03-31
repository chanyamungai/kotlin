class Circle{
    //properties
    var radius = 7
    var pie = 3.142

    //Behaviours
    fun circleArea(){
        val areaofCircle = pie*radius*radius
        println("he area of the circle is :" + areaofCircle)
    }

    fun circleCircumference () {
        val circumference= 2* pie* radius
        println("The cirumference of the circle is :" + circumference)
    }
}
// Create a class foor rectangles

fun main(){
    var myCircle =Circle()
    
    myCircle.circleArea()
    myCircle.circleCircumference()
    
}