package com.example.databasee

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Junction
import androidx.room.Relation
import com.google.android.gms.tasks.Tasks

@Entity(primaryKeys = ["taskId","tagId"])
data class TaskTagCrossRef(
    val taskId:Int,
    val tagId:Int
)


data class TaskWithTag(
    @Embedded val task: Task,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = TaskTagCrossRef::class,
            parentColumn = "taskId",
            entityColumn = "tagId"
        )


    )
    val tags:List<Tag>

)
data class TagWithTask(
    @Embedded val tag:Tag,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = TaskTagCrossRef::class,
            parentColumn = "tagId",
            entityColumn = "taskId"

        )

    )
    val tasks: List<Task>

)

