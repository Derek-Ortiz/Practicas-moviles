package ortiz.derek.c4.examu2.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ortiz.derek.c4.examu2.classs.UserDatabase
import ortiz.derek.c4.examu2.crud.UserDatabaseDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Singleton
    @Provides
    fun provideUserDao(userDatabase: UserDatabase): UserDatabaseDao = userDatabase.UserDAO()

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): UserDatabase =
        Room.databaseBuilder(
                context,
                UserDatabase::class.java,
                "user_db"
            ).fallbackToDestructiveMigration(false).build()
}
