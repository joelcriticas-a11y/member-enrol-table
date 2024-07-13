# AGM voting check: guided enrolment

A guided capture screen that coaches the member into a good enrolment photo before saving them.

## Decisions

**Everything runs on the device.** Checks that a member voting in person at a meeting is on the roll, once. A phone at the registration table should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `EnrolActivity` extends the SDK's `FaceCaptureActivity`, which shows an oval overlay, coaches the person and auto-captures when the face is acceptable. The result panel asks for a name and a member no., then `FaceGallery.enroll` applies the quality and duplicate checks.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.82 for matching and 0.55 for liveness are where I started.

**Rolls change between meetings. Rebuild the gallery from the current roll each time instead of carrying the old one.**

## Setup

- **SDK:** `app/libs/` needs the FaceOnLive aar (plus the capture module for the guided screen); it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Deploy to a phone, not an emulator.
- **Try it:** Tap *Start enrolment*, follow the oval, then fill in the name and the member no. on the review panel.

## Credit and related

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent.
