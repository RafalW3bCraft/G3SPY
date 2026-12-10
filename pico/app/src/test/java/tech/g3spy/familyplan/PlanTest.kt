package tech.g3spy.familyplan

import org.junit.Assert.*
import org.junit.Test

class PlanTest {
    @Test fun allocatesAndReturnsFiveMinutesForEachActivity() {
        for (type in ActivityType.entries) {
            val initial = Plan()
            val edited = initial.adjust(type, true)
            assertEquals(5, edited.minutes(type))
            assertEquals(55, edited.remaining)
            assertEquals(initial, edited.adjust(type, false))
            assertEquals(initial, initial.adjust(type, false))
        }
    }

    @Test fun fullBudgetCapsEveryCategory() {
        val full = Plan(30, 10, 15, 5)
        for (type in ActivityType.entries) assertEquals(full, full.adjust(type, true))
        val shifted = full.adjust(ActivityType.PLAY, false).adjust(ActivityType.CREATE, true)
        assertEquals(Plan(30, 10, 10, 10), shifted)
    }

    @Test fun changingBudgetKeepsAllocations() {
        val plan = Plan(60, 20, 10, 5)
        assertEquals(plan, plan.withBudget(30))
        assertEquals(plan, plan.withBudget(45))
        assertEquals(55, plan.withBudget(90).remaining)
        assertEquals(0, Plan(60, 10, 10, 10).withBudget(30).remaining)
    }

    @Test fun rejectsInvalidRestoredPlans() {
        for (invalid in listOf({ Plan(60, -5) }, { Plan(30, 30, 5) }, { Plan(60, 4) }, { Plan(45) })) {
            assertThrows(IllegalArgumentException::class.java) { invalid() }
        }
    }
}
