package com.example.studenthousingapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.studenthousingapp.data.House
import com.example.studenthousingapp.data.HouseDao
import com.example.studenthousingapp.data.Reservation
import com.example.studenthousingapp.data.User
import com.example.studenthousingapp.data.UserDao

@Database(
    entities = [User::class, House::class, Reservation::class],
    version = 3
)

abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    abstract fun houseDao(): HouseDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_housing_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance

                instance
            }
        }
    }
}