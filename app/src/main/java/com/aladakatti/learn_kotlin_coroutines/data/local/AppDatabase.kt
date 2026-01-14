package com.aladakatti.learn_kotlin_coroutines.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.aladakatti.learn_kotlin_coroutines.data.local.dao.UserDao
import com.aladakatti.learn_kotlin_coroutines.data.local.entity.User

@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

}