package com.example.labo_5

import android.app.Application
import androidx.room.Room
import com.example.labo_5.db.AppDatabase

class InitDatabase : Application() {
    companion object{
        lateinit var database: AppDatabase
    }

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "TaskDatabase"
        ).fallbackToDestructiveMigration().build()
    }
}