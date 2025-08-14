package com.example.databasee

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Task::class, SubTask::class,Tag::class, TaskTagCrossRef::class], version = 3, exportSchema = true)
@TypeConverters(Converters::class)

abstract class MyDatabase : RoomDatabase() {



    abstract fun taskDao(): TaskDao

    companion object { // STATIC
        @Volatile
        private var INSTANCE: MyDatabase? = null



        fun getDatabase(context: Context): MyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MyDatabase::class.java,
                    "Database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }


}