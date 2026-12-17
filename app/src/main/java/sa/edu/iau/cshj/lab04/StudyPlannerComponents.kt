package sa.edu.iau.cshj.lab04


import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox

// CSC 402 · Lecture 6 application — Study Planner
// Lecture slide: "Step 4 · Two stateless building blocks"
// Neither function has remember or a ViewModel: values come in, events go out.

// Given — read it, do not change it.
@Composable
fun TaskCount(count: Int) {
    Text("You have $count study tasks", style = MaterialTheme.typography.titleMedium)
}

@Composable
fun AddTaskRow(text: String, onTextChange: (String) -> Unit, onAdd: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,       // TODO 7b — pass the event on (no { } and no ( ))
            label = { Text("New task") },
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = onAdd) {      // TODO 7c — pass the event on: onAdd
            Text("Add")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddTaskRowPreview() {
    AddTaskRow(text = "Read Ch. 2", onTextChange = {}, onAdd = {})
}
@Composable
fun TaskItem(
    task: StudyTask,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task.id) }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { checked ->
                onDoneChange(task.id, checked)
            }
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(task.title)
            Text(task.course)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun TaskItemNotDonePreview() {
    TaskItem(
        task = StudyTask(1, "Read Chapter 7", "CSC 402"),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@Preview(showBackground = true)
@Composable
fun TaskItemDonePreview() {
    TaskItem(
        task = StudyTask(2, "Finish Lab 6", "CSC 402", true),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}
