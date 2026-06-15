package com.example.redbooklite.ui.publish

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.redbooklite.data.repository.NoteRepository

class PublishViewModel(private val repository: NoteRepository) : ViewModel() {

    fun publish(title: String, body: String, coverUri: String) {
        repository.publishNote(title, body, coverUri)
    }
}

class PublishViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return PublishViewModel(repository) as T
    }
}
