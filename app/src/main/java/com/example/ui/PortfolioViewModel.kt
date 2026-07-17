package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.BookingMessage
import com.example.data.BookingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BookingRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = BookingRepository(database.bookingDao())
    }

    // Reactively stream all sent messages from Room
    val sentMessages: StateFlow<List<BookingMessage>> = repository.allMessages
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Form inputs state
    private val _contactName = MutableStateFlow("")
    val contactName = _contactName.asStateFlow()

    private val _contactEmail = MutableStateFlow("")
    val contactEmail = _contactEmail.asStateFlow()

    private val _contactMessage = MutableStateFlow("")
    val contactMessage = _contactMessage.asStateFlow()

    // Status / Feedback
    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting = _isSubmitting.asStateFlow()

    private val _submissionSuccess = MutableStateFlow(false)
    val submissionSuccess = _submissionSuccess.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()

    // Synth playing state (which instrument is currently playing)
    private val _playingInstrument = MutableStateFlow<String?>(null)
    val playingInstrument = _playingInstrument.asStateFlow()

    fun updateName(name: String) {
        _contactName.value = name
    }

    fun updateEmail(email: String) {
        _contactEmail.value = email
    }

    fun updateMessage(message: String) {
        _contactMessage.value = message
    }

    fun sendBooking() {
        val nameVal = _contactName.value.trim()
        val emailVal = _contactEmail.value.trim()
        val msgVal = _contactMessage.value.trim()

        if (nameVal.isEmpty()) {
            _errorMessage.value = "Please enter your name"
            return
        }
        if (emailVal.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(emailVal).matches()) {
            _errorMessage.value = "Please enter a valid email address"
            return
        }
        if (msgVal.isEmpty()) {
            _errorMessage.value = "Please enter a details message for booking"
            return
        }

        _errorMessage.value = null
        _isSubmitting.value = true

        viewModelScope.launch {
            try {
                // Simulate quick API latency to make it look realistic and elegant
                kotlinx.coroutines.delay(800)

                val newBooking = BookingMessage(
                    name = nameVal,
                    email = emailVal,
                    message = msgVal
                )
                repository.insert(newBooking)

                // Reset inputs on success
                _contactName.value = ""
                _contactEmail.value = ""
                _contactMessage.value = ""
                _submissionSuccess.value = true
            } catch (e: Exception) {
                _errorMessage.value = "Failed to save inquiry: ${e.localizedMessage}"
            } finally {
                _isSubmitting.value = false
            }
        }
    }

    fun dismissSuccess() {
        _submissionSuccess.value = false
    }

    fun deleteBookingLog(id: Int) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }

    fun clearAllBookingLogs() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }

    fun playInstrumentSound(instrumentName: String) {
        if (_playingInstrument.value != null) return // debounce to prevent parallel synth resource clashes

        _playingInstrument.value = instrumentName
        viewModelScope.launch {
            val freq = when (instrumentName) {
                "Dootara" -> 293.66 // D4 folk pluck
                "Guitar" -> 196.00 // G3 warm pluck
                "Piano" -> 261.63 // Middle C acoustic decays
                "Cajon" -> 75.00 // woody thump
                "Ukulele" -> 392.00 // G4 bright pluck
                "Tanpura" -> 146.83 // continuous drone chord
                "Harmonium" -> 220.00 // multi reed
                "Percussion" -> 880.00 // high click block
                else -> 440.00
            }
            val isPlucked = when (instrumentName) {
                "Dootara", "Guitar", "Ukulele", "Percussion" -> true
                else -> false
            }
            val isDrone = when (instrumentName) {
                "Tanpura", "Harmonium" -> true
                else -> false
            }

            SoundSynth.playNote(freq, isPlucked, isDrone)
            _playingInstrument.value = null
        }
    }
}
