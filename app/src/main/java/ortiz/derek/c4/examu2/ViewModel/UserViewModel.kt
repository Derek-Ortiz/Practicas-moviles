package ortiz.derek.c4.examu2.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ortiz.derek.c4.examu2.model.User
import ortiz.derek.c4.examu2.repository.UserRepository
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val repository: UserRepository): ViewModel() {


    private val _usersList = MutableStateFlow<List<User>>(emptyList())

    val usersList = _usersList.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getAllUsers().collect { item ->
                if (item.isEmpty()){
                    _usersList.value = emptyList()

                }else{
                    _usersList.value = item
                }
            }
        }
    }

    fun addUser(user: User) = viewModelScope.launch { repository.addUser(user) }
    fun getLastUser(): User? {
       return usersList.value.lastOrNull()
    }
    fun updateUser(user: User) = viewModelScope.launch { repository.updateUser(user) }
    fun deleteUser(user: User) = viewModelScope.launch { repository.deleteUser(user) }


}