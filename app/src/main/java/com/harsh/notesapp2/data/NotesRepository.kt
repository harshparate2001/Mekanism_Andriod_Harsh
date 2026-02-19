package com.harsh.notesapp2.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import java.util.Date

object NotesRepository {

    private val _notes = MutableLiveData<List<Note>>(emptyList())
    val notes: LiveData<List<Note>> = _notes

    private var nextId = 1

    fun addNote(title: String, content: String) {
        val newNote = Note(id = nextId++, title = title, content = content, date = Date())
        val currentNotes = _notes.value?.toMutableList() ?: mutableListOf()
        currentNotes.add(0, newNote) // Add to the top of the list
        _notes.value = currentNotes
    }

    fun updateNote(note: Note) {
        val currentNotes = _notes.value?.toMutableList() ?: return
        val index = currentNotes.indexOfFirst { it.id == note.id }
        if (index != -1) {
            // Update date on edit
            val updatedNote = note.copy(date = Date())
            currentNotes[index] = updatedNote
            _notes.value = currentNotes
        }
    }

    fun deleteNote(note: Note) {
        val currentNotes = _notes.value?.toMutableList() ?: return
        currentNotes.removeAll { it.id == note.id }
        _notes.value = currentNotes
    }
}