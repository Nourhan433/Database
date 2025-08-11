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








