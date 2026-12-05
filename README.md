# Shikhun Greek 🇬🇷

A Bengali-first Greek learning Android app for Bangla speakers.

## Current status (5 December 2026)
This is an early Android MVP, not a finished production app or Play Store release.

## Implemented in the Android starter
- Bengali welcome screen and offline-first navigation
- Greek vocabulary grouped by everyday use and work categories
- Greek text, Latin transliteration, Bengali-script pronunciation and Bengali meaning
- Greek text-to-speech attempt using the device's Greek TTS voice (availability depends on the device)
- Multiple-choice beginner quiz with XP saved locally
- Searchable starter My Greece city directory
- Offline Help Center phrase cards for transport, housing, work, shopping, pharmacy and directions
- No account or personal-data collection in this starter

## Content data
- `app/src/main/assets/vocabulary-bn-el.json` contains a categorized offline vocabulary dataset.
- Bengali-script pronunciation is approximate and should be checked with native speakers/audio before public release.

## Build and release
- GitHub Actions workflow: `.github/workflows/android.yml`
- The last confirmed successful debug build was workflow run #11 for commit `53bd8f7` on 3 December 2026.
- Changes committed on 5 December have not yet been confirmed by a new build.
- A debug APK is for testing only. A signed release build, device testing, privacy/security review and Play Console compliance are still required.

## Not implemented yet
Live bus/train/ferry schedules and fares, verified live service directory, full Greece map/GPS, image translation, complete city coverage, audio recordings by native speakers, cloud sync, premium subscriptions, ads, bKash/Nagad/payment integration and production security monitoring.

Do not advertise this MVP as providing live travel data, legal/medical advice, or complete coverage.
