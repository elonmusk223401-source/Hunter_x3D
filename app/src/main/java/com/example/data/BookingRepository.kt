package com.example.data

import kotlinx.coroutines.flow.Flow

class BookingRepository(private val bookingDao: BookingDao) {
    val allMessages: Flow<List<BookingMessage>> = bookingDao.getAllMessages()

    suspend fun insert(message: BookingMessage) {
        bookingDao.insertMessage(message)
    }

    suspend fun deleteById(id: Int) {
        bookingDao.deleteMessageById(id)
    }

    suspend fun clearAll() {
        bookingDao.deleteAllMessages()
    }
}
