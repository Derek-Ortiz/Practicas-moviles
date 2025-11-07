package ortiz.derek.c4.examu2.Views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
//import ortiz.derek.c4.examu2.ChangeTheme
import ortiz.derek.c4.examu2.classs.DarkModeStore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeTheme(navController: NavController,darkMode: Boolean, darkModeScope: DarkModeStore){

    Scaffold(
        topBar ={
            CenterAlignedTopAppBar(
                title ={
                    Text("Change Theme")
                },
                navigationIcon ={
                    IconButton(
                        onClick ={
                            navController.popBackStack()
                        }
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack, contentDescription = "regresar")
                    }
                }
            )
        }
    ) {
        ChangeThemeButton(it, navController,darkMode, darkModeScope )

    }
}

@Composable
fun ChangeThemeButton(paddingValues: PaddingValues, navController: NavController, darkMode: Boolean, darkModeScope: DarkModeStore){

    Column() {
        ChangeTheme(darkMode, darkModeScope)
    }

}

@Composable
fun ChangeTheme(darkMode: Boolean, darkModeScope: DarkModeStore){

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    Column(
        horizontalAlignment =Alignment.CenterHorizontally,
        verticalArrangement =Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text("Cambia el tema de la app")

        Switch( checked = darkMode, onCheckedChange = {
                isChecked -> scope.launch { darkModeScope.saveDarkMode(isChecked) }
        })

    }

}


