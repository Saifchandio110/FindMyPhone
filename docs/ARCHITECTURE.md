# Architecture

## Goal

Provide an offline phone-finder experience activated by the English wake phrase “Where is my phone?” without replacing Google Assistant.

## Planned components

1. **Detection capability probe** — inspect device-supported Android sound-trigger capabilities and available models/APIs. Do not assume privileged DSP access.
2. **Hardware detector adapter** — optional integration only if the device exposes a supported, permitted API to a normal third-party app.
3. **Software detector adapter** — local wake-word engine running only while the user has explicitly enabled listening. No cloud recognition.
4. **Detection manager** — selects a supported detector, reports its actual state, and falls back only when the fallback can legally and safely obtain microphone access.
5. **Listening foreground service** — visible ongoing notification, explicit start/stop controls, and correct microphone foreground-service declarations/permissions for each Android version.
6. **Alarm controller** — requests the permitted alarm audio behavior, explains any DND limitations, and provides a clear stop action.

## Detection flow

User enables listening → capability probe → permitted hardware detector if available; otherwise software detector → phrase match → alarm controller → user stops alarm.

## Non-goals

- Replacing the default assistant.
- Hidden microphone use.
- Continuous audio recording or uploading.
- Claiming guaranteed operation after force-stop, reboot, OS restrictions, or battery-management intervention.

## Engineering rules

- Keep detection behind interfaces so hardware/software implementations can be tested independently.
- Never report “listening” unless a detector is genuinely active.
- Handle microphone permission denial and service startup failure explicitly.
- Do not change system settings without user consent.
- Test on the actual DE2118 device before claiming compatibility.
