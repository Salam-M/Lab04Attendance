
package sa.edu.iau.cshj.lab04.ui
import android.content.Intent
import android.widget.Toast
import android.content.ActivityNotFoundException
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// ---------- Home ----------
@Composable
fun HomeScreen(
    onWebsiteClick: () -> Unit,
    onCallClick: () -> Unit,
    onCoursesClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("CSC Courses", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onWebsiteClick) { Text("University website") }
        Button(onClick = onCallClick) { Text("Call the department") }
        Button(onClick = onCoursesClick) { Text("Browse courses") }
    }
}

// ---------- Course list ----------
data class CourseListUiState(
    val courses: List<String> = emptyList()
)

@Composable
fun CourseListScreen(
    uiState: CourseListUiState,
    onCourseClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Courses", style = MaterialTheme.typography.headlineMedium)
        uiState.courses.forEach { code ->
            Button(onClick = { onCourseClick(code) }) { Text(code) }
        }
    }
}

@Composable
fun CourseListRoute(onCourseClick: (String) -> Unit) {
    CourseListScreen(
        uiState = CourseListUiState(listOf("CSC 402", "CSC 231", "CSC 311")),
        onCourseClick = onCourseClick
    )
}

// ---------- Course detail ----------
data class CourseDetailUiState(
    val code: String = ""
)

@Composable
fun CourseDetailScreen(
    uiState: CourseDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.code, style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onShareClick) { Text("Share") }
        OutlinedButton(onClick = onBackClick) { Text("Back") }
    }
}

@Composable
fun CourseDetailRoute(code: String, onBackClick: () -> Unit) {
    val context = LocalContext.current // used in Task 4

    CourseDetailScreen(
        uiState = CourseDetailUiState(code = code),

        onShareClick = {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Check out this course: $code")
            }

            val shareIntent = Intent.createChooser(sendIntent, "Share via")

            try {
                context.startActivity(shareIntent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(
                    context,
                    "No app available to share",
                    Toast.LENGTH_SHORT
                ).show()
            }
        },
        onBackClick = onBackClick
    )
}
