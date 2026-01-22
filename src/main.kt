fun main(args: Array<String> ) {
    val circle : Shape = Circle()
    val square : Shape = Square()
    val triangle : Shape = Triangle()
    val equilateralTriangle : Shape = EquilateralTriangle()

    print("Enter circle dimensions: ")
    (circle as Circle).setDimensions(readln().toInt())
    println("Shape Name: ${circle.name}")
    println("Dimensions:")
    circle.printDimensions()
    println("Area: ${circle.getArea()}")

    print("Enter square dimensions: ")
    (square as Square).setDimensions(readln().toInt(), readln().toInt())
    println("Shape Name: ${square.name}")
    println("Dimensions:")
    square.printDimensions()
    println("Area: ${square.getArea()}")

    print("Enter triangle dimensions: ")
    (triangle as Triangle).setDimensions(readln().toInt(), readln().toInt(), readln().toInt())
    println("Shape Name: ${triangle.name}")
    println("Dimensions:")
    triangle.printDimensions()
    println("Area: ${triangle.getArea()}")

    print("Enter equilateral triangle dimensions: ")
    (equilateralTriangle as EquilateralTriangle).setDimensions(readln().toInt())
    println("Shape Name: ${equilateralTriangle.name}")
    println("Dimensions:")
    equilateralTriangle.printDimensions()
    println("Area: ${equilateralTriangle.getArea()}")
}