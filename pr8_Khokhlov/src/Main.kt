fun main()
{
    println("Введите количество сеансов")
    val s = readln()!!.toInt()
    val seanes = mutableListOf<Cinema>()
    for (i in 1..s)
    {
        println("Сеанс №$i")
        var cinema: Cinema = Cinema()
        println("Введите название фильма")
        cinema.nameP = readln()
        println("Введите время сеанса")
        cinema.seans = readln()
        println("Стоимость билета")
        cinema.priceT = readln()!!.toDouble()
        println("Зал")
        cinema.zal = readln()
        println("Количество зрителей")
        cinema.watchers = readln()!!.toInt()
        println("")
        seanes.add(cinema)
    }
    for (i in 0..seanes.count()-1)
    {
        println("Сеанс №${i+1}")
        println(seanes[i].info())
        println(seanes[i].viruchka())
        val vmest = 100
        println(if(seanes[i].isPrib(vmest)) "Фильм прибыльный" else "Фильм не прибыльный")
        println("")
    }
}