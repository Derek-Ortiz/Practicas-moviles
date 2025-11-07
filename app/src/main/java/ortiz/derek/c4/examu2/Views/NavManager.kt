package ortiz.derek.c4.examu2.Views

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ortiz.derek.c4.examu2.ViewModel.UserViewModel
import ortiz.derek.c4.examu2.classs.DarkModeStore
import ortiz.derek.c4.examu2.repository.UserRepository


@Composable
fun NavManager(darkMode: Boolean, darkModeScope: DarkModeStore, userVm : UserViewModel){

    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = "Home"

    ){
        composable ("Home"){
            HomeView(navController)

        }
        composable ("ChangeTeam"){
            ChangeTheme(navController, darkMode, darkModeScope)

        }
        composable ("Users"){
            ViewUsers(navController, userVm)
        }
        composable ("ViewUsers"){
            ViewListUsers(userVm, navController)
        }


    }
}