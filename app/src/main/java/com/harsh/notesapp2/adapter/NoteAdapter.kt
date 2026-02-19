package com.harsh.notesapp2.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.harsh.notesapp2.data.Note
import com.harsh.notesapp2.databinding.NoteItemBinding

class NoteAdapter(
    private var notes: List<Note>,
    private val onNoteClicked: (Note) -> Unit,
    private val onNoteLongClicked: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = NoteItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.bind(notes[position])
    }

    override fun getItemCount() = notes.size

    fun getNoteAt(position: Int): Note {
        return notes[position]
    }

    fun updateNotes(newNotes: List<Note>) {
        notes = newNotes
        notifyDataSetChanged()
    }

    inner class NoteViewHolder(private val binding: NoteItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(note: Note) {
            binding.noteTitle.text = note.title
            binding.noteContent.text = note.content
            (binding.root as? com.google.android.material.card.MaterialCardView)?.setCardBackgroundColor(ContextCompat.getColor(binding.root.context, note.color))

            binding.root.setOnClickListener {
                onNoteClicked(note)
            }
            binding.root.setOnLongClickListener {
                onNoteLongClicked(note)
                true
            }
        }
    }
}