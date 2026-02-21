class Cinema() {
    var nameP: String = ""
    var seans: String = ""
    var priceT: Double = 0.0
    var zal: String = ""
    var watchers: Int = 0

    fun info() {
        println(
            "Фильм: $nameP," +
                    "\nСеанс: $seans," +
                    "\nСтоимость билета: $priceT," +
                    "\nЗал: $zal," +
                    "\nКоличество зрителей: $watchers"
        )
    }
    fun viruchka()
    {
        var total = priceT * watchers
        println("Выручка за фильм: $total")
    }
    fun isPrib(vmest: Int): Boolean {
        val zap = watchers.toDouble() / vmest * 100
        return zap > 70
    }
}
