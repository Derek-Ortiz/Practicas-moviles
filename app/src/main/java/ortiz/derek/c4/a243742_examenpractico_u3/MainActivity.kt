package ortiz.derek.c4.a243742_examenpractico_u3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import ortiz.derek.c4.a243742_examenpractico_u3.navigation.NavManager
import ortiz.derek.c4.a243742_examenpractico_u3.ui.theme._243742_ExamenPracticoU3Theme
import ortiz.derek.c4.a243742_examenpractico_u3.views.ButtonBar

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _243742_ExamenPracticoU3Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(bottomBar = { ButtonBar(navController = navController) }) { innerPadding ->
        NavManager(navController = navController, modifier = Modifier.padding(innerPadding))
    }
}