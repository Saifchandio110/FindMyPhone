# FindMyPhone

Offline-first Android phone finder for the wake phrase **“Where is my phone?”**

## Project status

**Phase 1 — repository foundation.** This repository currently contains the Android project scaffold and technical documentation. Wake-word detection, hardware DSP integration, alarm playback, and device validation are not implemented yet.

## Product decisions

- Target device: OnePlus Nord N200 5G (DE2118), Android 12, build `DE2118_11_C.37`.
- Native Android app written in Kotlin with Jetpack Compose.
- English wake phrase: “Where is my phone?”
- Do not replace Google Assistant as the default assistant.
- Strict privacy: no audio recordings saved or uploaded; wake-word processing is intended to remain on-device.
- Hybrid detection goal: investigate accessible hardware sound-trigger support first, with an on-device software detector as fallback.
- Listening must be explicitly enabled by the user and visibly indicated.

## Important platform constraints

Android does not guarantee that an ordinary third-party app can access privileged always-on DSP hotword detection. Hardware support and API access must be verified on the actual device. The software fallback requires microphone access and an Android foreground service, and Android/OnePlus may restrict background starts, reboot recovery, and battery behavior. Do not describe 24/7 operation as guaranteed.

## Build

Open this project in Android Studio (recent stable version), allow Gradle sync, then run the `app` configuration on an Android device.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Device compatibility](docs/DEVICE-COMPATIBILITY.md)
- [Privacy](docs/PRIVACY.md)
- [Roadmap](ROADMAP.md)

## Safety and privacy

The app must only listen after the user explicitly enables listening, show a persistent notification while using the microphone, and provide a clear stop control. It must not secretly record, store, or transmit microphone audio.
