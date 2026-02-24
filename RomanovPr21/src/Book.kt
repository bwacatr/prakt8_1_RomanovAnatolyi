class Book{
    var name: String = ""
    var author: String = ""
    var year: Int = 0
    var volume: Int = 0

    constructor(_name: String, _author: String, _year: Int, _volume: Int)
    {
        name = _name
        author = _author
        year = _year
        volume = _volume
    }

    fun GetName(): String {
        return name
    }

    fun SetName(a: String) {
        name = a
    }

    fun GetAuthor(): String {
        return author
    }

    fun SetAuthor(a: String) {
        author = a
    }

    fun GetYear(): Int {
        return year
    }

    fun SetYear(a: Int) {
        year = a
    }

    fun GetVolume(): Int {
        return volume
    }

    fun SetVolume(a: Int) {
        volume = a
    }

    fun PrintInfo()
    {
        println("Название: $name, Автор: $author, Год выпуска: $year, Объем: $volume")
    }

    fun PrintAllInfo(book: Array<Book>)
    {
        for (i in 0..book.size - 1) {
            book[i].PrintInfo()
        }
    }

    fun SetInfo(book: Array<Book>)
    {
        for (i in 0..book.size - 1)
        {
            println("Введите название книги")
            book[i].name = readln()
            println("Введите автора книги")
            book[i].author = readln()
            println("Введите год выпуска книги")
            do {
                book[i].year = readln().toInt()
            }
            while (book[i].year < 0)
            println("Введите объем в листах книги")
            do {
                book[i].volume = readln().toInt()
            }
            while (book[i].volume < 1)
        }
    }
}