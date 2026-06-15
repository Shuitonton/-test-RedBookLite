package com.example.redbooklite.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.redbooklite.data.repository.NoteRepository
import com.example.redbooklite.model.Note

class DetailViewModel(
    private val repository: NoteRepository,
    private val noteId: String
) : ViewModel() {

    private val _note = MutableLiveData<Note?>()
    val note: LiveData<Note?> get() = _note

    private val _likedNote = MutableLiveData<Note?>()
    val likedNote: LiveData<Note?> get() = _likedNote

    init {
        loadNote()
    }

    private fun loadNote() {
        _note.value = repository.getNoteById(noteId)
    }

    fun toggleLike() {
        repository.incrementLike(noteId)
        val updated = repository.getNoteById(noteId)
        _likedNote.value = updated
        _note.value = updated
    }
}

class DetailViewModelFactory(
    private val repository: NoteRepository,
    private val noteId: String
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return DetailViewModel(repository, noteId) as T
    }
}
