package com.example.databasee

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
//one to many
@Entity("subtasks")
data class SubTask(
    @PrimaryKey(true)
    val id:Int=0,

    val taskId:Int, //fk
    val title:String,
)
