package sa.edu.iau.cshj.lab08

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import sa.edu.iau.cshj.lab08.ui.theme.Lab08Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createReminderChannel(this)
        scheduleDailyReminder(this)

        enableEdgeToEdge()

        setContent {
            Lab08Theme {
                TodayRoute()
            }
        }
    }
}