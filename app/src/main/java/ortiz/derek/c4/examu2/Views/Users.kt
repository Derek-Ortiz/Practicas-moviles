package ortiz.derek.c4.examu2.Views

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonColors
import androidx.compose.material.Colors
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import ortiz.derek.c4.examu2.ViewModel.UserViewModel
import ortiz.derek.c4.examu2.classs.UserDatabase
import ortiz.derek.c4.examu2.model.User
import ortiz.derek.c4.examu2.repository.UserRepository
import androidx.compose.runtime.collectAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewUsers(navController: NavController, userVm : UserViewModel){
    Scaffold(
        topBar ={
            CenterAlignedTopAppBar(
                title ={
                    Text("Crear usuarios")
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
        UsersButton(it, userVm, navController )
    }

}

@Composable
fun UsersButton(paddingValues: PaddingValues, userVm : UserViewModel, navController: NavController){

    val scope = rememberCoroutineScope()
    Column(
        horizontalAlignment =Alignment.CenterHorizontally,
        verticalArrangement =Arrangement.Center,
        modifier = Modifier.padding(paddingValues)
            .fillMaxSize()

    ) {
        var name by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var id by remember { mutableStateOf(0) }


        Text("Ingresa el nombre del usuario")
        TextField(value = name, onValueChange = { name = it})


        Spacer(modifier = Modifier.height(16.dp))

        Text("Ingresa la contraseña")

        TextField(value = password, onValueChange = { password = it})

        Spacer(modifier = Modifier.height(16.dp))

        var user = User(id = id, name = name, password = password)

        Button( onClick = {


            scope.launch {
                if (user.name.isNotEmpty() && user.password.isNotEmpty() ){
                    userVm.addUser(user)

                }
            }

        }
            ) {
            Text("Guardar usuario")
        }
        if (user.name.isEmpty() && user.password.isEmpty()){
            Text("Complete los campos")
        }

        var users = userVm.usersList.collectAsState().value
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {

                navController.navigate("ViewUsers")

            }

        ) {
            Text("Ver usuario")
        }


    }

}





