package com.harsh.notesapp2.ui

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.harsh.notesapp2.R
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
        enableEdgeToEdge()
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        currentNote = intent.getSerializableExtra("note") as? Note

        currentNote?.let {
            binding.noteTitleEditText.setText(it.title)
            binding.noteContentEditText.setText(it.content)
        }

        onBackPressedDispatcher.addCallback(this) {
            handleBackPress()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.add_edit_note_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                handleBackPress()
                true
            }
            R.id.action_save -> {
                saveNote()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun handleBackPress() {
        if (hasChanges()) {
            showSaveChangesDialog()
        } else {
            finish()
        }
    }

    private fun hasChanges(): Boolean {
        val title = binding.noteTitleEditText.text.toString()
        val content = binding.noteContentEditText.text.toString()

        return if (currentNote != null) {
            title != currentNote!!.title || content != currentNote!!.content
        } else {
            title.isNotEmpty() || content.isNotEmpty()
        }
    }

    private fun showSaveChangesDialog() {
        AlertDialog.Builder(this, R.style.Theme_App_Dialog)
            .setTitle("Save changes?")
            .setMessage("Do you want to save your changes?")
            .setPositiveButton("Save") { _, _ ->
                saveNote()
            }
            .setNegativeButton("Discard") { _, _ ->
                showDiscardChangesDialog()
            }
            .setNeutralButton("Cancel", null)
            .show()
    }

    private fun showDiscardChangesDialog() {
        AlertDialog.Builder(this, R.style.Theme_App_Dialog)
            .setTitle("Discard changes?")
            .setMessage("Are you sure you want to discard your changes?")
            .setPositiveButton("Discard") { _, _ ->
                finish()
            }
            .setNegativeButton("Keep", null)
            .show()
    }

    private fun saveNote() {
        val title = binding.noteTitleEditText.text.toString()
        val content = binding.noteContentEditText.text.toString()

        if (title.isNotEmpty() || content.isNotEmpty()) {
            currentNote?.let {
                val updatedNote = it.copy(title = title, content = content, date = Date())
                viewModel.updateNote(updatedNote)
            } ?: run {
                viewModel.addNote(title, content)
            }
        }
        finish()
    }
}