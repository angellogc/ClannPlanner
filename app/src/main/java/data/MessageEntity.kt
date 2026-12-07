package com.angello.clannplanner.data

import androidx.room.Entity
import androidx.room.PrimaryKey
// Entidad de mensaje
@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val remitenteId: Long,
    val texto: String,
    val timestamp: Long
)