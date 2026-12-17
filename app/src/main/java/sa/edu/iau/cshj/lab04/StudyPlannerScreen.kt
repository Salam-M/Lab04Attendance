package sa.edu.iau.cshj.lab04

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private fun sampleTasks() = listOf(
    StudyTask(1, "Read Chapter 7", "CSC 402"),
    StudyTask(2, "Finish Assignment", "Database"),
    StudyTask(3, "Review Lecture", "Cybersecurity"),
    StudyTask(4, "Study for Quiz", "AI"),
    StudyTask(5, "Complete Lab", "CSC 402")
)

private val tasksSaver = listSaver<List<StudyTask>, Any>(
    save = { tasks ->
        tasks.flatMap {
            listOf(it.id, it.title, it.course, it.isDone)
        }
    },
    restore = { values ->
        values.chunked(4).map {
            StudyTask(
                id = it[0] as Int,
                title = it[1] as String,
                course = it[2] as String,
                isDone = it[3] as Boolean
            )
        }
    }
)

@Composable
fun StudyPlannerRoute(
    onTaskClick: (StudyTask) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var tasks by rememberSaveable(stateSaver = tasksSaver) {
        mutableStateOf(sampleTasks())
    }

    var draft by rememberSaveable {
        mutableStateOf("")
    }

    PlannerHomeScreen(
        uiState = StudyPlannerUiState(tasks),
        draft = draft,
        onDraftChange = { draft = it },

        onAddTask = {
            if (draft.isNotBlank()) {
                val newId = (tasks.maxOfOrNull { it.id } ?: 0) + 1

                tasks = tasks + StudyTask(
                    newId,
                    draft.trim(),
                    "CSC 402"
                )
                draft = ""
            }
        },

        onDoneChange = { id, done ->
            tasks = tasks.map {
                if (it.id == id)
                    it.copy(isDone = done)
                else it
            }
        },

        onTaskClick = { id ->
            tasks.find { it.id == id }?.let(onTaskClick)
        },

        modifier = modifier
    )
}

@Composable
fun PlannerHomeScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    onTaskClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Welcome to Study Planner",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            "${uiState.tasks.count { it.isDone }} " +
                    "of ${uiState.tasks.size} done"
        )

        AddTaskRow(
            text = draft,
            onTextChange = onDraftChange,
            onAdd = onAddTask
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(
                items = uiState.tasks,
                key = { it.id }
            ) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlannerHomeScreenPreview() {
    PlannerHomeScreen(
        uiState = StudyPlannerUiState(sampleTasks()),
        draft = "",
        onDraftChange = {},
        onAddTask = {},
        onDoneChange = { _, _ -> },
        onTaskClick = {}
    )
}