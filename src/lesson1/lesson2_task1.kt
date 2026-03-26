package lesson1

import java.util.*

object Main {
    @JvmStatic
    fun main(args: Array<String>) {
        var counter = 5

        while (counter > 0) {
            println(counter)
            counter--
        }

        println("Реклама закончилась!")
    }
}


object Main {
    @JvmStatic
    fun main(args: Array<String>) {
        val scanner = Scanner(System.`in`)
        var password: String
        val secret = "засекречено"

        do {
            print("Введите пароль: ")
            password = scanner.nextLine()
        } while (password != secret)

        println("Доступ разрешён")
    }
}