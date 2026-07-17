package com.example.ui

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.sin

object SoundSynth {
    private const val SAMPLE_RATE = 22050

    suspend fun playNote(frequency: Double, isPlucked: Boolean, isDrone: Boolean = false) = withContext(Dispatchers.Default) {
        try {
            val durationSec = if (isDrone) 1.5 else 0.8
            val numSamples = (durationSec * SAMPLE_RATE).toInt()
            val sample = FloatArray(numSamples)
            
            for (i in 0 until numSamples) {
                val t = i.toDouble() / SAMPLE_RATE
                // Base sine wave
                var value = sin(2.0 * Math.PI * frequency * t)
                
                // Add harmonics for rich acoustic flavor (wood/string)
                if (isPlucked) {
                    // String pluck has 2nd and 3rd harmonics
                    value += 0.5 * sin(2.0 * Math.PI * (frequency * 2.0) * t)
                    value += 0.2 * sin(2.0 * Math.PI * (frequency * 3.0) * t)
                    // Pluck decay envelope
                    val decay = kotlin.math.exp(-4.0 * t)
                    value *= decay
                } else if (isDrone) {
                    // Reed instrument / Harmonium / Tanpura has rich odd harmonics
                    value += 0.6 * sin(2.0 * Math.PI * (frequency * 1.5) * t) // Perfect fifth
                    value += 0.4 * sin(2.0 * Math.PI * (frequency * 2.0) * t)
                    value += 0.3 * sin(2.0 * Math.PI * (frequency * 3.0) * t)
                    // Fade out envelope gently
                    val envelope = if (t > 1.2) (1.5 - t) / 0.3 else 1.0
                    value *= envelope * 0.4
                } else {
                    // Normal smooth wave with decay
                    val decay = kotlin.math.exp(-2.5 * t)
                    value *= decay
                }

                // Hard limit to prevent clipping
                if (value > 1.0) value = 1.0
                if (value < -1.0) value = -1.0
                
                sample[i] = value.toFloat()
            }

            // Convert to 16-bit PCM buffer
            val buffer = ShortArray(numSamples)
            for (i in sample.indices) {
                buffer[i] = (sample[i] * 32767).toInt().toShort()
            }

            val bufferSize = numSamples * 2
            val audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferSize)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            audioTrack.write(buffer, 0, buffer.size)
            audioTrack.play()
            
            // Wait for playback and release
            kotlinx.coroutines.delay((durationSec * 1000).toLong())
            audioTrack.stop()
            audioTrack.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
