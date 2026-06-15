package com.example.redbooklite.ui.feed

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.example.redbooklite.data.repository.NoteRepository
import com.example.redbooklite.model.Note
import kotlinx.coroutines.flow.map

class FeedViewModel(private val repository: NoteRepository) : ViewModel() {

    val notes = repository.getAllNotes()
        .map { it.sortedByDescending { n -> n.timestamp } }
        .asLiveData()

    fun likeNote(note: Note) {
        repository.incrementLike(note.id)
    }
}

class FeedViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return FeedViewModel(repository) as T
    }
}
