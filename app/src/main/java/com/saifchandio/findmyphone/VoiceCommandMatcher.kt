package com.saifchandio.findmyphone

/**
 * Matches the configured wake phrase in locally-produced recognition text.
 * This class does not access a microphone or perform speech recognition.
 */
object VoiceCommandMatcher {
    private const val WAKE_PHRASE = "where is my phone"

    fun matches(transcript: String): Boolean {
        val normalized = transcript
            .lowercase()
            .replace(Regex("[^a-z0-9\\s]"), " ")
            .trim()
            .replace(Regex("\\s+"), " ")

        if (normalized.isEmpty()) return false
        return normalized.split(" ").windowed(
            size = WAKE_PHRASE.split(" ").size,
            partialWindows = false
        ).any { it.joinToString(" ") == WAKE_PHRASE }
    }
}
