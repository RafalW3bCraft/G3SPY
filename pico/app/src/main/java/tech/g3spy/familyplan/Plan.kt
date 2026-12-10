package tech.g3spy.familyplan

internal enum class ActivityType(val label: String) {
    LEARN("Learn"), PLAY("Play"), CREATE("Create")
}

/** One token is five minutes. Every edit returns a new plan or keeps the valid current one. */
internal data class Plan(
    val budget: Int = 60,
    val learn: Int = 0,
    val play: Int = 0,
    val create: Int = 0
) {
    init {
        require(budget in budgets)
        require(listOf(learn, play, create).all { it in 0..budget && it % step == 0 })
        require(learn + play + create <= budget)
    }

    val remaining get() = budget - learn - play - create

    fun minutes(type: ActivityType) = when (type) {
        ActivityType.LEARN -> learn
        ActivityType.PLAY -> play
        ActivityType.CREATE -> create
    }

    fun adjust(type: ActivityType, add: Boolean): Plan {
        if ((add && remaining < step) || (!add && minutes(type) < step)) return this
        val delta = if (add) step else -step
        return when (type) {
            ActivityType.LEARN -> copy(learn = learn + delta)
            ActivityType.PLAY -> copy(play = play + delta)
            ActivityType.CREATE -> copy(create = create + delta)
        }
    }

    fun withBudget(value: Int): Plan {
        if (value !in budgets || value < budget - remaining) return this
        return copy(budget = value)
    }

    companion object {
        val budgets = listOf(30, 60, 90)
        const val step = 5
    }
}
