package com.example.databasee

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id:Int =0,
    @ColumnInfo("title")
    val title: String,
    val description:String,
    val date: Date,


    )
