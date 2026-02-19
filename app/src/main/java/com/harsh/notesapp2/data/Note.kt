package com.harsh.notesapp2.data

import java.io.Serializable
import java.util.Date

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val date: Date,
    val color: Int
) : Serializable
