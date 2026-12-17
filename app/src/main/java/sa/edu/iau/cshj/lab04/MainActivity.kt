
package sa.edu.iau.cshj.lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import sa.edu.iau.cshj.lab04.ui.HomeScreen
import sa.edu.iau.cshj.lab04.ui.CourseListRoute
import sa.edu.iau.cshj.lab04.ui.CourseDetailRoute
import sa.edu.iau.cshj.lab04.ui.theme.Lab04AttendanceTheme
import android.content.Intent
import android.content.ActivityNotFoundException
import android.net.Uri
import android.widget.Toast

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab04AttendanceTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = StudyPlanner                ) {
                    composable<Home> {
                        HomeScreen(

                            onWebsiteClick = {
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("https://www.iau.edu.sa")
                                )

                                try {
                                    startActivity(intent)
                                } catch (e: ActivityNotFoundException) {
                                    Toast.makeText(
                                        this@MainActivity,
                                        "No browser available",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },

                            onCallClick = {
                                val intent = Intent(
                                    Intent.ACTION_DIAL,
                                    Uri.parse("tel:0133333333")
                                )

                                try {
                                    startActivity(intent)
                                } catch (e: ActivityNotFoundException) {
                                    Toast.makeText(
                                        this@MainActivity,
                                        "No dialer available",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                            onCoursesClick = {
                                navController.navigate(CourseList)
                            }
                        )
                    }

                    composable<CourseList> {
                        CourseListRoute(
                            onCourseClick = { code ->
                                navController.navigate(CourseDetail(code))
                            }
                        )
                    }

                    composable<CourseDetail> { backStackEntry ->
                        val detail: CourseDetail = backStackEntry.toRoute()

                        CourseDetailRoute(
                            code = detail.code,
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable<StudyPlanner> {
                        StudyPlannerRoute(
                            onTaskClick = { task ->
                                navController.navigate(
                                    StudyTaskDetail(
                                        id = task.id,
                                        title = task.title,
                                        course = task.course,
                                        isDone = task.isDone
                                    )
                                )
                            }
                        )
                    }

                    composable<StudyTaskDetail> { backStackEntry ->

                        val task = backStackEntry.toRoute<StudyTaskDetail>()

                        StudyTaskDetailRoute(
                            task = task,

                            onBackClick = {
                                navController.popBackStack()
                            },

                            onShareClick = {
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(
                                        Intent.EXTRA_TEXT,
                                        "${task.title} - ${task.course}"
                                    )
                                }

                                startActivity(
                                    Intent.createChooser(intent, "Share Task")
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
