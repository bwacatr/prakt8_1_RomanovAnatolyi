fun main() {
    try {
        var book = Array(3) { i -> Book("", "", 0, 0) }

        book[0].SetInfo(book)

        println("Список книг:")
        book[0].PrintAllInfo(book)
    }
    catch (e: NumberFormatException)
    {
        println("Неверный тип данных")
    }

}

