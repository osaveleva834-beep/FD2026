package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var successfulWaterings: Int = 0
    private val ripeTomatoes = mutableListOf<Tomato>()
    fun water(can: WateringCan): Unit {
        can.pour()
        successfulWaterings++

        if (successfulWaterings == 3) {
            ripeTomatoes.add(Tomato(variety))
            successfulWaterings = 0
        }
    }
    fun peek(): Tomato? {
        return ripeTomatoes.firstOrNull()
    }


    fun harvest(): Tomato {
        return ripeTomatoes.removeFirstOrNull() ?: noTomato()
    }
    private fun noTomato(): Nothing {
        throw NoTomatoException()
    }
}
