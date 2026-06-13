
package com.example.labo_5.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labo_5.InitDatabase
import com.example.labo_5.model.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeneralViewModel: ViewModel() {

    private val taskDao = InitDatabase.database.taskDao()


    val tasks: StateFlow<List<Task>> = taskDao.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(task: Task) {

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                taskDao.insertTask(task)
            }
        }
    }
}