package com.harsh.notesapp2.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.harsh.notesapp2.R
import com.harsh.notesapp2.viewmodel.SortBy
import java.util.Date
import kotlin.random.Random

object NotesRepository {

    private val _notes = MutableLiveData<List<Note>>(emptyList())
    private val _filteredNotes = MutableLiveData<List<Note>>(emptyList())
    val filteredNotes: LiveData<List<Note>> = _filteredNotes

    private var searchQuery = ""
    private var sortBy = SortBy.DATE_DESC

    private var nextId = 1

    private val noteColors = listOf(
        R.color.noteColor1,
        R.color.noteColor2,
        R.color.noteColor3,
        R.color.noteColor4,
        R.color.noteColor5,
        R.color.noteColor6
    )

    fun addNote(title: String, content: String) {
        val color = noteColors[Random.nextInt(noteColors.size)]
        val newNote = Note(id = nextId++, title = title, content = content, date = Date(), color = color)
        val currentNotes = _notes.value?.toMutableList() ?: mutableListOf()
        currentNotes.add(0, newNote)
        _notes.value = currentNotes
        updateFilteredNotes()
    }

    fun updateNote(note: Note) {
        val currentNotes = _notes.value?.toMutableList() ?: return
        val index = currentNotes.indexOfFirst { it.id == note.id }
        if (index != -1) {
            val updatedNote = note.copy(date = Date())
            currentNotes[index] = updatedNote
            _notes.value = currentNotes
            updateFilteredNotes()
        }
    }

    fun deleteNote(note: Note) {
        val currentNotes = _notes.value?.toMutableList() ?: return
        currentNotes.removeAll { it.id == note.id }
        _notes.value = currentNotes
        updateFilteredNotes()
    }

    fun searchNotes(query: String) {
        searchQuery = query
        updateFilteredNotes()
    }

    fun sortNotes(sortBy: SortBy) {
        this.sortBy = sortBy
        updateFilteredNotes()
    }

    private fun updateFilteredNotes() {
        val filtered = _notes.value?.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                    it.content.contains(searchQuery, ignoreCase = true)
        }

        val sorted = when (sortBy) {
            SortBy.DATE_ASC -> filtered?.sortedBy { it.date }
            SortBy.DATE_DESC -> filtered?.sortedByDescending { it.date }
        }

        _filteredNotes.value = sorted ?: emptyList()
    }
}