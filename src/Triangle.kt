open class Triangle (name : String = "Triangle") : Shape (name) {

    private var sideA: Int = 0

    private var sideB: Int = 0

    private var sideC: Int = 0

    override fun printDimensions() {
        println("Triangle: $sideA, $sideB, $sideC")
    }

    fun setDimensions (sideA: Int, sideB: Int, sideC: Int) {
        this.sideA = sideA
        this.sideB = sideB
        this.sideC = sideC
    }

    override fun getArea(): Double {
        val s = (sideA + sideB + sideC).toDouble() / 2
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC))
    }
}

