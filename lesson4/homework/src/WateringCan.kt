package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    private var water: Int = capacity

    init {
        require(capacity > 0)
    }

    fun pour(): Unit {
        if (water == 0) {
            throw EmptyWateringCanException()
        } else {
            water--
        }
    }


    fun refill(): Unit {
        water = capacity
    }
}
