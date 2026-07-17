package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "booking_messages")
data class BookingMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "Sent (Saved locally)"
)
