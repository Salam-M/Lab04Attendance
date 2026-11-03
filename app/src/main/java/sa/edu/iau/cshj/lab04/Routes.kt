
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