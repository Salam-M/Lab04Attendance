package sa.edu.iau.cshj.lab08

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodayViewModel : ViewModel() {

    private val repository = FakeTaskRepository()

    private val _uiState = MutableStateFlow(TodayUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            val tasks = repository.loadTodayTasks()

            _uiState.update {
                it.copy(
                    isLoading = false,
                    tasks = tasks
                )
            }
        }
    }

    fun onDoneChange(id: Int, done: Boolean) {
        viewModelScope.launch {

            repository.setDone(id, done)

            _uiState.update { state ->
                state.copy(
                    tasks = state.tasks.map { task ->
                        if (task.id == id)
                            task.copy(isDone = done)
                        else task
                    },
                    message = if (done)
                        "Marked as done"
                    else
                        "Marked as not done"
                )
            }
        }
    }

    fun clearMessage() {
        _uiState.update {
            it.copy(message = null)
        }
    }
}