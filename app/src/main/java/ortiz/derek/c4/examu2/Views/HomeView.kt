package ortiz.derek.c4.examu2.Views

import androidx.compose.foundation.Image
import androidx.compose.foundation.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController){
    Scaffold(
        topBar ={
            CenterAlignedTopAppBar(
                title ={
                    Text("Dashboard")
                }
            )
        }
    ) {
        Content(it, navController)
    }

}

@Composable
fun Content(paddingValues: PaddingValues, navController: NavController){

    Column(
        modifier = Modifier.fillMaxSize()
            .wrapContentSize(Alignment.Center)
            .padding(paddingValues)
    ) {
        Box(
            modifier = Modifier
                .padding(16.dp)
                .clickable{
                    navController.navigate("ChangeTeam")
                }
        ){

            Row() {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "",
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurface
                )
                Text("Cambiar tema")


            }



        }

        Box(
            modifier = Modifier
                .padding(16.dp)
                .clickable{
                    navController.navigate("Users")
                }
        ){
            Row() {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Icono de usuario",
                    tint = MaterialTheme.colorScheme.onBackground
                )
                Text("Boton usuarios")


            }

        }


    }


}