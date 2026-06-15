package com.example.redbooklite.data.local

import android.content.Context
import com.example.redbooklite.model.Note
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

class NoteLocalStore(context: Context) {

    private val gson = Gson()
    private val jsonFile: File = File(context.filesDir, "notes.json")
    private val scope = CoroutineScope(Dispatchers.IO)

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    init {
        loadFromFile()
    }

    private fun loadFromFile() {
        scope.launch {
            try {
                if (jsonFile.exists()) {
                    val json = jsonFile.readText()
                    val type = object : TypeToken<List<Note>>() {}.type
                    val list: List<Note> = gson.fromJson(json, type) ?: emptyList()
                    _notes.value = list
                } else {
                    // First launch: load seed data
                    val seed = SeedData.generate()
                    _notes.value = seed
                    saveToFile(seed)
                }
            } catch (e: Exception) {
                _notes.value = SeedData.generate()
            }
        }
    }

    private fun saveToFile(list: List<Note>) {
        try {
            val json = gson.toJson(list)
            jsonFile.writeText(json)
            _notes.value = list
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getAll(): StateFlow<List<Note>> = notes

    fun addNote(note: Note) {
        val updated = _notes.value.toMutableList()
        updated.add(0, note) // newest first
        saveToFile(updated)
    }

    fun getById(id: String): Note? {
        return _notes.value.find { it.id == id }
    }

    fun updateLikeCount(id: String, newCount: Int) {
        val updated = _notes.value.map { note ->
            if (note.id == id) note.copy(likeCount = newCount) else note
        }
        saveToFile(updated)
    }

    fun getMine(): List<Note> {
        return _notes.value.filter { it.isMine }
    }
}
