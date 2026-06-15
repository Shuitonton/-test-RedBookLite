package com.example.redbooklite.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.example.redbooklite.data.repository.NoteRepository
import kotlinx.coroutines.flow.map

class ProfileViewModel(private val repository: NoteRepository) : ViewModel() {

    val notes = repository.getAllNotes()
        .map { list -> list.filter { it.isMine }.sortedByDescending { it.timestamp } }
        .asLiveData()

    fun likeNote(note: com.example.redbooklite.model.Note) {
        repository.incrementLike(note.id)
    }
}

class ProfileViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ProfileViewModel(repository) as T
    }
}
