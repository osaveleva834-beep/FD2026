package homework5

/**
 * 1. Найди первый доступный кружок.
 *
 * preferences — названия кружков в порядке предпочтения ученика.
 * seats — название кружка -> число свободных мест. Числа неотрицательные.
 * Верни первый кружок из preferences, где мест больше нуля. Кружки, которых
 * нет в seats, пропускай, как и кружки с нулём мест. Если ничего не подходит,
 * в том числе если preferences пуст, верни null. Входные коллекции не меняй.
 *
 * Пример: ["Роботы", "Шахматы"] и {"Роботы": 1, "Шахматы": 2} -> "Роботы".
 * Выбираем первое предпочтение со свободным местом, а не максимум мест.
 *
 * Подсказка: используй firstOrNull совместно с getOrDefault.
 */
fun findClub(preferences: List<String>, seats: Map<String, Int>): String? {
    for(i in preferences) {
        val av = seats.getOrDefault(key = i, defaultValue = 0)
        if (av>0) {
            return i
        }
    }
    return null
}