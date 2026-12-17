package sa.edu.iau.cshj.lab04

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class StudyPlannerUiState(
    val tasks: List<StudyTask> = emptyList()
)

class StudyPlannerViewModel : ViewModel() {

    var uiState by mutableStateOf(StudyPlannerUiState())
        private set

    fun addTask(title: String) {
        if (title.isNotBlank()) {
            val newId = (uiState.tasks.maxOfOrNull { it.id } ?: 0) + 1

            uiState = uiState.copy(
                tasks = uiState.tasks + StudyTask(
                    id = newId,
                    title = title.trim(),
                    course = "CSC 402"
                )
            )
        }
    }
}