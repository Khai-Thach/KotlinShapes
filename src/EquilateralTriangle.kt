class EquilateralTriangle : Triangle ("Equilateral Triangle") {
    private var side: Int = 0

    fun setDimensions(side: Int) {
        super.setDimensions(side, side, side)
    }
}

