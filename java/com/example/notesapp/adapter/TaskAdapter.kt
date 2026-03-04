package com.example.notesapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.R
import com.example.notesapp.data.Task

class TaskAdapter(
    private val tasks: List<Task>,
    private val onDelete: (Task) -> Unit,
    private val onToggleComplete: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.taskTitle)
        val desc: TextView = view.findViewById(R.id.taskDesc)
        val deleteBtn: ImageButton = view.findViewById(R.id.deleteBtn)
        val checkBox: CheckBox = view.findViewById(R.id.completedCheck)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.title.text = task.title
        holder.desc.text = task.description
        holder.checkBox.isChecked = task.isCompleted

        holder.deleteBtn.setOnClickListener { onDelete(task) }
        holder.checkBox.setOnCheckedChangeListener { _, _ -> onToggleComplete(task) }
    }

    override fun getItemCount() = tasks.size
}