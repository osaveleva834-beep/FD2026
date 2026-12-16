package homework5

data class Application(val student: String, val preferences: List<String>)

data class Enrollment(
    val assigned: Map<String, String>,
    val waiting: List<String>,
    val remaining: Map<String, Int>,
)

/**
 * 2. Распредели места.
 *
 * Обрабатывай applications в исходном порядке. Идентификаторы учеников
 * уникальны: на каждого ученика приходит ровно одна заявка. limits содержит
 * неотрицательные лимиты мест по кружкам.
 *
 * Для каждой заявки используй findClub с текущими остатками мест. Если выбрал
 * кружок, добавь пару «ученик -> кружок» в assigned и уменьши остаток на одно
 * место. Иначе добавь ученика в конец waiting. Для следующей заявки используй
 * уже обновлённые остатки. В remaining должны остаться все исходные кружки,
 * включая те, где мест стало ноль. Порядок ключей карт не важен.
 * Не меняй ни одну из входных коллекций.
 *
 * Пример: в «Роботах» и «Медиа» по одному месту. Ира хочет в «Роботы»,
 * Лев — сначала в «Роботы», затем в «Медиа», Ян — только в «Медиа».
 * Ира попадает в «Роботы», Лев в «Медиа», Ян остаётся в waiting.
 * Остаток по обоим кружкам — 0. Для пустого списка заявок лимиты не меняются.
 *
 * Подсказка: сделай рабочую копию лимитов через toMutableMap(). После выбора
 * кружка он точно есть в карте остатков, поэтому можно использовать getValue.
 */
fun enroll(applications: List<Application>, limits: Map<String, Int>): Enrollment {
    val climits = limits.toMutableMap()
    val assigned = mutableMapOf<String, String>()
    val waiting = mutableListOf<String>()
    for (app in applications) {
        val chosenClub = findClub(app.preferences, seats = climits)
        if (chosenClub != null) {
            assigned[app.student] = chosenClub
            climits[chosenClub] = climits.getValue(key = chosenClub) - 1
        } else {
            waiting.add(app.student)
        }
    }
    return Enrollment(assigned = assigned, waiting = waiting, remaining = climits)
}