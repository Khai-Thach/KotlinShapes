abstract class Shape (name: String) : Dimensionable {
    val name = name

    public open fun getArea(): Double {
        return 0.0
    }

}

