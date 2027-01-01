package com.saifchandio.findmyphone

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VoiceCommandMatcherTest {
    @Test
    fun matchesExactPhrase() {
        assertTrue(VoiceCommandMatcher.matches("Where is my phone?"))
    }

    @Test
    fun ignoresCaseAndExtraWhitespace() {
        assertTrue(VoiceCommandMatcher.matches("  WHERE   IS my   PHONE  "))
    }

    @Test
    fun matchesPhraseInsideRecognizedSentence() {
        assertTrue(VoiceCommandMatcher.matches("Hey, where is my phone, please?"))
    }

    @Test
    fun rejectsIncompletePhrase() {
        assertFalse(VoiceCommandMatcher.matches("Where is my"))
    }

    @Test
    fun rejectsDifferentWordOrder() {
        assertFalse(VoiceCommandMatcher.matches("My phone is where"))
    }

    @Test
    fun rejectsEmptyInput() {
        assertFalse(VoiceCommandMatcher.matches("   "))
    }
}
