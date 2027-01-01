# Device compatibility investigation

## Target device

- Model: OnePlus Nord N200 5G
- Model identifier: DE2118
- Android version reported by owner: Android 12
- Build number: DE2118_11_C.37
- Baseband: Q_V1_P14
- Kernel: 5.4.254-qgki-gea8c3f3383bc
- SoC family: Qualcomm Snapdragon 480 (reported device specification)

## Current findings

The supplied About > Version screenshot confirms the build, baseband, and kernel values above. It does **not** prove that the device exposes a DSP sound-trigger model or third-party hotword API.

## Required tests

- [ ] Capture complete Android build fingerprint and security patch level.
- [ ] Inspect audio policy and available audio input devices using ADB.
- [ ] Inspect Sound Trigger service availability and advertised modules, if accessible.
- [ ] Determine whether any sound-trigger API is available to an ordinary app without becoming the default assistant.
- [ ] Verify software detector microphone behavior with screen locked.
- [ ] Measure standby battery use over a controlled test period.
- [ ] Test Android 12 background-service and microphone restrictions.
- [ ] Test OnePlus battery optimization behavior.

## ADB diagnostics (read-only)

With USB debugging enabled and the device authorized:

```sh
adb devices
adb shell getprop ro.build.fingerprint
adb shell getprop ro.build.version.release
adb shell getprop ro.build.version.sdk
adb shell getprop ro.build.version.security_patch
adb shell dumpsys -l
adb shell dumpsys media.audio_flinger
adb shell dumpsys audio
```

Some diagnostic services or details may be unavailable to shell users. An absent or inaccessible service is not proof that the underlying silicon lacks DSP capability; it only limits what can be established through this test.

Do not root the phone, unlock its bootloader, or modify system partitions for this investigation.
