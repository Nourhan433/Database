package com.example.databasee

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.databasee.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collectIndexed
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Date


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: MyDatabase
    private lateinit var taskDao: TaskDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = MyDatabase.getDatabase(this)
        taskDao = db.taskDao()

        // Insert a task when button clicke
        binding.btnadd.setOnClickListener {
            val currentDate= Date()
            val title = binding.etTitle.text.toString()
            val desc = binding.etDescription.text.toString()
            if (title.isNotEmpty() && desc.isNotEmpty()) {
                lifecycleScope.launch {
                    taskDao.insertTask(Task(title = title, description = desc, date = currentDate))
                }
            }
        }

        binding.btnAddSubtask.setOnClickListener {
            val subtaskTitle=binding.etSubtaskTitle.text.toString()
            if(subtaskTitle.isNotEmpty()){
                lifecycleScope.launch {
                    val tasks =taskDao.getAllTasks().collectLatest {
                        list -> val lastTask = list.last()
                        taskDao.insertSubTask(SubTask(taskId = lastTask.id, title = subtaskTitle))
                    }
                }
            }
        }
        lifecycleScope.launch {
            taskDao.getTasksWithSubTasks().collectLatest {
                taskWithSubs -> binding.tvTaks.text=taskWithSubs.joinToString("\n"){
                    taskWithSubs -> val subs=taskWithSubs.subtasks.joinToString { it.title }
                "${taskWithSubs.task.title} - Subs:[$subs]"
            }
            }
        }

        binding.btnAddTag.setOnClickListener {
            val tagName=binding.etTag.text.toString()
            if (tagName.isNotEmpty()){
                lifecycleScope.launch {
                    taskDao.insertTag(Tag(name = tagName))
                }
            }
        }
        binding.btnAssignTag.setOnClickListener {
            val taskIdText=binding.etTaskId.text.toString()
            val tagIdText=binding.etTagId.text.toString()
            if (taskIdText.isNotEmpty()&& tagIdText.isNotEmpty()){
                val taskId=taskIdText.toInt()
                val tagId=tagIdText.toInt()
                lifecycleScope.launch {
                    taskDao.insertTaskTagCrossRef(TaskTagCrossRef(taskId,tagId))
                }
            }
        }

        //show tasks with tags
        lifecycleScope.launch {
            taskDao.getTaskWithTag().collectLatest {
                list -> binding.tvTaks.text=list.joinToString("\n"){
                    taskWithTag -> val tags=taskWithTag.tags.joinToString { it.name }
                "Task ${taskWithTag.task.id}:${taskWithTag.task.title} [Tags: $tags]"


            }
            }
        }

        val addTwo:(Int) ->Int ={ X-> x+2}





        // Observe tasks
        lifecycleScope.launch {
            taskDao.getAllTasks().collectLatest { tasks ->
                binding.tvTaks.text = tasks.joinToString("\n") {
                    "${it.id}: ${it.title} - ${it.description}, created at ${it.date}"
                }
            }
        }
    }
}








