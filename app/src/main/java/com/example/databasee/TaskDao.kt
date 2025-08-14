package com.example.databasee

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
@Dao
interface TaskDao {
    @Insert
   suspend fun insertTask(task: Task)
    @Delete
    suspend fun deleteTask(task:Task)

    @Update
    suspend fun updateTask(task:Task)

    @Query("Select * from tasks ORDER BY id ASC")
    fun getAllTasks(): Flow<List<Task>>
    @Insert
    suspend fun insertSubTask(subTask: SubTask)

    @Transaction
    @Query("SELECT * FROM tasks")
    fun getTasksWithSubTasks():Flow<List<TaskWithSubTasks>>

    @Insert
    suspend fun insertTag(tag:Tag)

    @Insert
    suspend fun insertTaskTagCrossRef(crossRef: TaskTagCrossRef)


    @Transaction
    @Query("SELECT * FROM tasks")
    fun getTaskWithTag():Flow<List<TaskWithTag>>

 @Transaction
 @Query("SELECT * FROM tags")
 fun getTagsWithTasks():Flow<List<TagWithTask>>





}