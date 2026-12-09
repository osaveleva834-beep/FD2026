package homework

sealed interface HarvestResult {
    data class Picked(val tomato: Tomato) : HarvestResult
    data object NotRipe : HarvestResult
}

fun tryHarvest(bush: TomatoBush): HarvestResult {
    val result = try {
        val tomato = bush.harvest()
        HarvestResult.Picked(tomato)
    } catch (e: NoTomatoException){
        HarvestResult.NotRipe
    }
    return result
}

fun showHarvest(bush: TomatoBush): Unit {
    val result = tryHarvest(bush)

    try {
        when (result) {
            is HarvestResult.Picked -> {
                println("Собрали: ${result.tomato.label()}")
            }

            is HarvestResult.NotRipe -> {
                println("Собирать пока рано")
            }
        }
    } finally {
        println("Осмотр завершён")
    }
}

fun main() {
    val bush = TomatoBush("  Черри  ")
    val can = WateringCan()
    repeat(2) { bush.water(can) }
    println(bush.peek()?.label() ?: "Плода пока нет")
    showHarvest(bush)
    try {
        bush.water(can)
    } catch (e: EmptyWateringCanException) {
        println("Лейка пуста, доливаем воду")
        can.refill()
        bush.water(can)
    }
    showHarvest(bush)
    check(bush.peek() == null)

}
