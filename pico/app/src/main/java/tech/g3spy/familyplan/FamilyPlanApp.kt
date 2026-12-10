package tech.g3spy.familyplan

import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.design.windows.Subwindow
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.pico.spatial.ui.foundation.dsl.launch
import com.pico.spatial.ui.platform.stub.SpatialLaunchActivity

class PlanActivity : SpatialLaunchActivity()

class FamilyPlanApp : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::showPlan)
    }

    private fun showPlan(scope: SpatialAppScope) = with(scope) {
        DefaultWindowContainer {
            PicoTheme {
                PlanBoard(Modifier.windowConstraints(minWidth = 960.dp, minHeight = 640.dp))
            }
        }
    }
}

private val planSaver = listSaver<Plan, Int>(
    save = { listOf(it.budget, it.learn, it.play, it.create) },
    restore = { Plan(it[0], it[1], it[2], it[3]) }
)

@Composable
private fun PlanBoard(modifier: Modifier) {
    var plan by rememberSaveable(stateSaver = planSaver) { mutableStateOf(Plan()) }
    var showSummary by rememberSaveable { mutableStateOf(false) }
    Column(modifier.fillMaxSize().background(Color(0xff192d37)).verticalScroll(rememberScrollState())
        .padding(36.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Family screen-time plan", style = PicoTheme.typography.headlineLarge)
        Text("Choose a total, then divide the time together in five-minute steps.")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Plan.budgets.forEach { budget ->
                Button(onClick = { plan = plan.withBudget(budget) },
                    enabled = budget != plan.budget && budget >= plan.budget - plan.remaining) {
                    Text("$budget min")
                }
            }
        }
        Text("${plan.remaining} of ${plan.budget} minutes available", style = PicoTheme.typography.titleMedium)
        ActivityType.entries.forEach { type ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("${type.label}   ·   ${plan.minutes(type)} min", modifier = Modifier.weight(1f),
                    style = PicoTheme.typography.headlineLarge)
                Button(onClick = { plan = plan.adjust(type, false) }, enabled = plan.minutes(type) > 0) {
                    Text("−5 min")
                }
                Button(onClick = { plan = plan.adjust(type, true) }, enabled = plan.remaining >= Plan.step) {
                    Text("+5 min")
                }
            }
        }
        Button(onClick = { showSummary = true }) { Text("Review our plan") }
    }
    if (showSummary) {
        Subwindow {
            Column(Modifier.fillMaxSize().background(Color(0xff163632)).verticalScroll(rememberScrollState())
                .padding(32.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Our plan", style = PicoTheme.typography.headlineLarge)
                ActivityType.entries.forEach { Text("${it.label}   ·   ${plan.minutes(it)} minutes") }
                Text("Unallocated   ·   ${plan.remaining} minutes")
                Text("Total budget   ·   ${plan.budget} minutes")
                Button(onClick = { showSummary = false }) { Text("Close summary") }
            }
        }
    }
}
