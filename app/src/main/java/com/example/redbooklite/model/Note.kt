package com.example.redbooklite.model

import java.util.UUID

data class Note(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "",
    val body: String = "",
    val coverUri: String = "",
    val author: String = "",
    val isMine: Boolean = false,
    var likeCount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)
