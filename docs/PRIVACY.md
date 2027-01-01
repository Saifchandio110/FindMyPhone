# Privacy requirements

- Wake-word processing is intended to happen entirely on-device.
- Do not upload microphone audio.
- Do not save raw audio recordings.
- Do not collect voiceprints or build speaker identity profiles.
- Microphone use must be explicitly enabled by the user.
- Show a persistent, accurate notification while a microphone foreground service is active.
- Provide an immediate stop-listening control.
- Explain microphone permission purpose before requesting it.
- Keep diagnostic logs free of audio content and sensitive speech.
- If local model files are required, document their source, license, and integrity.
