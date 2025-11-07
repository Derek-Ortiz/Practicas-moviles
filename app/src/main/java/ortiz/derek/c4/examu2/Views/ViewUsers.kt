package ortiz.derek.c4.examu2.Views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ortiz.derek.c4.examu2.ViewModel.UserViewModel
import ortiz.derek.c4.examu2.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewListUsers(userVM: UserViewModel, navController: NavController) {
    Column() {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text("Ver usuarios")
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                contentDescription = "regresar"
                            )
                        }
                    }
                )
            }
        ) {
            Column(modifier = Modifier.padding(it)) {
                cardUser(userVM.usersList.value)
            }

        }

    }


}
@Composable
fun cardUser( userList: List<User> ){
    LazyColumn (
        modifier = Modifier
            .padding(horizontal = 10.dp)

    ){
        items(userList){
                user ->
            Box(
                modifier = Modifier
                    .clickable {


                    }

                    .clip(RoundedCornerShape(10))
//                    .border(width = 2.dp, color = Color(0xFF0033FF))
                    .fillMaxWidth()
                    .size(
                        height = 100.dp,
                        width = 100.dp
                    )
                    .background(color = MaterialTheme.colorScheme.primary)
                    .wrapContentSize(Alignment.Center)
            ) {
                Column {
                    Text("ID del usuario: "+user.id,
                        color = MaterialTheme.colorScheme.onPrimary)
                    Text("Nombre del usuario: "+user.name,
                        color = MaterialTheme.colorScheme.onPrimary)
                    Text("Contraseña: "+user.password,
                        color = MaterialTheme.colorScheme.onPrimary)

                }

            }
            Spacer(modifier = Modifier.height((10.dp)))
        }
    }

}