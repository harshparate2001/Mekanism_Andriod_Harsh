package com.harsh.notesapp2.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.harsh.notesapp2.data.Note
import com.harsh.notesapp2.databinding.ActivityAddEditNoteBinding
import com.harsh.notesapp2.viewmodel.NotesViewModel
import java.util.Date

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditNoteBinding
    private val viewModel: NotesViewModel by viewModels()
    private var currentNote: Note? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentNote = intent.getSerializableExtra("note") as? Note

        currentNote?.let {
            binding.noteTitleEditText.setText(it.title)
            binding.noteContentEditText.setText(it.content)
        }

        binding.saveButton.setOnClickListener {
            val title = binding.noteTitleEditText.text.toString()
            val content = binding.noteContentEditText.text.toString()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                currentNote?.let {
                    val updatedNote = it.copy(title = title, content = content, date = Date())
                    viewModel.updateNote(updatedNote)
                } ?: run {
                    viewModel.addNote(title, content)
                }
                finish()
            }
        }
    }
}