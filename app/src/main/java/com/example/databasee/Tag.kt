package com.example.databasee

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("tags")
data class Tag(
    @PrimaryKey(true)
    val id:Int=0,
    val name: String
)
