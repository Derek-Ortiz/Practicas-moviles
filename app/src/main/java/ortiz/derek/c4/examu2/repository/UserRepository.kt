package ortiz.derek.c4.examu2.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn
import ortiz.derek.c4.examu2.classs.UserDatabase
import ortiz.derek.c4.examu2.crud.UserDatabaseDao
import ortiz.derek.c4.examu2.model.User
import javax.inject.Inject


class UserRepository @Inject constructor(private val userDatabaseDao: UserDatabaseDao) {


    suspend fun addUser(user: User){
        userDatabaseDao.insertUser(user)
    }
    suspend fun updateUser(user: User){
        userDatabaseDao.updateUser(user)
    }
    suspend fun deleteUser(user: User){
        userDatabaseDao.deleteUser(user)
    }

    fun getAllUsers(): Flow<List<User>> = userDatabaseDao.getUsers().flowOn(Dispatchers.IO).conflate()
    fun getUserById(id: Int): Flow<User> = userDatabaseDao.getUserById(id).flowOn(Dispatchers.IO).conflate()

}