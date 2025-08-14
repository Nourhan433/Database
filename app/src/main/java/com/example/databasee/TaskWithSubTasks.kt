package com.example.databasee

import androidx.room.Embedded
import androidx.room.Relation

data class TaskWithSubTasks(
    @Embedded val task:Task,

    @Relation(
        parentColumn = "id",
        entityColumn = "taskId"

    )

    val subtasks:List<SubTask>
)
