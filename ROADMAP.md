# Roadmap

## Phase 0 — Device compatibility
- [x] Record target model and supplied firmware build.
- [ ] Run read-only ADB capability inspection.
- [ ] Establish whether third-party DSP hotword access is available.
- [ ] Measure software-listener battery impact.

## Phase 1 — Android project foundation
- [x] Create native Kotlin/Compose project scaffold.
- [x] Add project documentation and privacy requirements.
- [ ] Open and sync project in Android Studio.
- [ ] Build and install a debug APK.

## Phase 2 — Detector prototype
- [x] Add a pure local wake-phrase matching component (recognition engine not connected).
- [ ] Evaluate local wake-word engines and model licenses.
- [ ] Implement software detector with explicit user start/stop.
- [ ] Add truthful listening/error states.

## Phase 3 — Alarm
- [x] Implement alarm playback and stop control (manual in-app test; device verification pending).
- [ ] Test silent mode and DND behavior on target device.
- [ ] Respect Android volume and notification policies.

## Phase 4 — Reliability
- [ ] Test screen-off behavior and battery optimization.
- [ ] Handle reboot and service restart limitations transparently.
- [ ] Run extended standby tests.

## Release criteria

Do not call the app “24/7 reliable” until extended real-device tests support that claim. No feature is complete based only on compiling; it must also be tested on the target phone.
