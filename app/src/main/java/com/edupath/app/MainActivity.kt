package com.edupath.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.edupath.app.core.designsystem.EduPathTheme
import com.edupath.app.navigation.EduPathNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EduPathTheme {
                EduPathNavHost()
            }
        }
    }
}
