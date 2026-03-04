package com.example.notesapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.notesapp.data.Task
import com.example.notesapp.viewmodel.TaskViewModel

class AddNoteActivity : AppCompatActivity() {

    private val viewModel: TaskViewModel by viewModels()
    private lateinit var titleInput: EditText
    private lateinit var descInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        titleInput = findViewById(R.id.editTitle)
        descInput = findViewById(R.id.editDesc)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val title = titleInput.text.toString()
            val desc = descInput.text.toString()

            if (title.isBlank()) {
                Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val task = Task(title = title, description = desc)
            viewModel.insert(task)
            finish()
        }
    }
}