package sa.edu.iau.cshj.lab04

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StudyTaskDetailRoute(
    task: StudyTaskDetail,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    StudyTaskDetailScreen(
        task = task,
        onBackClick = onBackClick,
        onShareClick = onShareClick,
        modifier = modifier
    )
}

@Composable
fun StudyTaskDetailScreen(
    task: StudyTaskDetail,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Task Details",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Task ID: ${task.id}")
        Text("Title: ${task.title}")
        Text("Course: ${task.course}")

        Text(
            if (task.isDone) "Status: Completed"
            else "Status: Not completed"
        )

        Button(onClick = onShareClick) {
            Text("Share Task")
        }

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}