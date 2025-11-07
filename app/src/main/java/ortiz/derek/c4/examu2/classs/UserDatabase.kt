package ortiz.derek.c4.examu2.classs

import androidx.room.Database
import androidx.room.RoomDatabase
import ortiz.derek.c4.examu2.crud.UserDatabaseDao
import ortiz.derek.c4.examu2.model.User


@Database(entities = [User::class], version = 1, exportSchema = false)

abstract class UserDatabase: RoomDatabase() {


    abstract fun UserDAO(): UserDatabaseDao
}