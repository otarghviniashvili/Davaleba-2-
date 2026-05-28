package com.example.studentform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.example.studentform.ui.theme.StudentFormScreen
import com.example.studentform.ui.theme.StudentFormTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudentFormTheme {
                Surface {
                    StudentFormScreen()
                }
            }
        }
    }
}