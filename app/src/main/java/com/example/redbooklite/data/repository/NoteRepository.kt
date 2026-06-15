package com.example.redbooklite.data.repository

import com.example.redbooklite.data.local.NoteLocalStore
import com.example.redbooklite.model.Note
import kotlinx.coroutines.flow.StateFlow

class NoteRepository(private val store: NoteLocalStore) {

    fun getAllNotes(): StateFlow<List<Note>> = store.getAll()

    fun getNoteById(id: String): Note? = store.getById(id)

    fun getMineNotes(): List<Note> = store.getMine()

    fun publishNote(title: String, body: String, coverUri: String) {
        val note = Note(
            title = title,
            body = body,
            coverUri = coverUri,
            author = "我",
            isMine = true,
            likeCount = 0
        )
        store.addNote(note)
    }

    fun incrementLike(id: String) {
        val note = store.getById(id) ?: return
        store.updateLikeCount(id, note.likeCount + 1)
    }
}
