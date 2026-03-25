fun main() {
    val applegePrice: Double = 59.90
    val applesAmount: Int = 3

    var totalPrice = applegePrice * applesAmount

    totalPrice += totalPrice * 0.05

    println(totalPrice)
}