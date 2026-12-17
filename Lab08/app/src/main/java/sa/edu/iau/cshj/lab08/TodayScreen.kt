package sa.edu.iau.cshj.lab08

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun TodayRoute(
    viewModel: TodayViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(uiState.message) {
        uiState.message?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearMessage()
        }
    }

    TodayScreen(
        uiState = uiState,
        onDoneChange = viewModel::onDoneChange,

        onHelpClick = {
            scope.launch {
                snackbarHostState.showSnackbar(
                    "Tick a task when you finish it"
                )
            }
        },

        snackbarHostState = snackbarHostState,
        modifier = modifier
    )
}

@Composable
fun TodayScreen(
    uiState: TodayUiState,
    onDoneChange: (Int, Boolean) -> Unit,
    onHelpClick: () -> Unit,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Today's Tasks",
                style = MaterialTheme.typography.headlineMedium
            )

            Button(onClick = onHelpClick) {
                Text("Help")
            }

            if (uiState.isLoading) {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

            } else {

                LazyColumn {
                    items(
                        items = uiState.tasks,
                        key = { it.id }
                    ) { task ->

                        TaskRow(
                            task = task,
                            onDoneChange = onDoneChange
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TaskRow(
    task: StudyTask,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { checked ->
                onDoneChange(task.id, checked)
            }
        )

        Column {
            Text(task.title)
            Text(task.course)
        }
    }
}