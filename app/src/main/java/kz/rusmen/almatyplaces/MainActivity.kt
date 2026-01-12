package kz.rusmen.almatyplaces

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import kz.rusmen.almatyplaces.ui.AlmatyPlacesApp
import kz.rusmen.almatyplaces.ui.theme.AlmatyPlacesTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlmatyPlacesTheme {
                val windowSize = calculateWindowSizeClass(this)
                AlmatyPlacesApp(
                    windowWidth = windowSize.widthSizeClass
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AlmatyPlacesAppPreview() {
    AlmatyPlacesTheme {
        AlmatyPlacesApp(windowWidth = WindowWidthSizeClass.Compact)
    }
}

@Preview(showBackground = true, widthDp = 700)
@Composable
fun AlmatyPlacesAppMediumPreview() {
    AlmatyPlacesTheme {
        AlmatyPlacesApp(windowWidth = WindowWidthSizeClass.Medium)
    }
}

@Preview(showBackground = true, widthDp = 1000)
@Composable
fun AlmatyPlacesAppExpandedPreview() {
    AlmatyPlacesTheme {
        AlmatyPlacesApp(windowWidth = WindowWidthSizeClass.Expanded)
    }
}
