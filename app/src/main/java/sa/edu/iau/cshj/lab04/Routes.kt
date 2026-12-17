
package sa.edu.iau.cshj.lab04

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object CourseList

@Serializable
data class CourseDetail(val code: String)
@Serializable
object StudyPlanner

@Serializable
data class StudyTaskDetail(
    val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean
)