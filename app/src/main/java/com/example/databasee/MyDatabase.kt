package com.example.databasee

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Task::class], version = 2, exportSchema = true)
@TypeConverters(Converters::class)

abstract class MyDatabase : RoomDatabase() {



    abstract fun taskDao(): TaskDao

    companion object { // STATIC
        @Volatile
        private var INSTANCE: MyDatabase? = null

        val Migration_2_3= object: Migration(1,2){
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE tasks ADD COLUMN date INTEGER")
            }

        }

        fun getDatabase(context: Context): MyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MyDatabase::class.java,
                    "task_database"
                ).addMigrations(Migration_2_3).build()
                INSTANCE = instance
                instance
            }
        }
    }


}