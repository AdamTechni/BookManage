package com.example.bookmanage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.bookmanage.data.local.ThemeManager
import com.example.bookmanage.ui.navigation.BookExplorerNavigation
import com.example.bookmanage.ui.theme.BookManageTheme

class MainActivity : ComponentActivity() {
    private lateinit var themeManager: ThemeManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        themeManager = ThemeManager(this)
        
        enableEdgeToEdge()
        setContent {
            val isDarkMode by themeManager.isDarkMode.collectAsState()
            
            BookManageTheme(darkTheme = isDarkMode) {
                BookExplorerNavigation(themeManager = themeManager)
            }
        }
    }
}