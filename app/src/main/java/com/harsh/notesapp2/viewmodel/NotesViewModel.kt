package com.harsh.notesapp2.viewmodel

import androidx.lifecycle.ViewModel
import com.harsh.notesapp2.data.Note
import com.harsh.notesapp2.data.NotesRepository

class NotesViewModel : ViewModel() {

    val filteredNotes = NotesRepository.filteredNotes

    fun addNote(title: String, content: String) {
        NotesRepository.addNote(title, content)
    }

    fun updateNote(note: Note) {
        NotesRepository.updateNote(note)
    }

    fun deleteNote(note: Note) {
        NotesRepository.deleteNote(note)
    }

    fun searchNotes(query: String) {
        NotesRepository.searchNotes(query)
    }

    fun sortNotes(sortBy: SortBy) {
        NotesRepository.sortNotes(sortBy)
    }
}