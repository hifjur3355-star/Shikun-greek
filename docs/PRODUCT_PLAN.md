# Shikhun Greek — Product Plan

## Audience and language
Bangla-speaking learners of modern Greek, especially people living and working in Greece. Bangla is the primary explanation language, with Greek spelling, Latin transliteration, Bengali-script pronunciation and Bengali meaning.

## Implemented in the current starter MVP (not production complete)
- Native Android home screen with the requested Assalamu alaikum greeting.
- Offline vocabulary sections: daily conversation, painting, construction, restaurant, olive/agriculture, cleaning/hotel, factory/shop, driving/delivery, and business/accounting.
- Tap a vocabulary card to request Greek text-to-speech from the device.
- A 20-question beginner multiple-choice quiz with Bangla prompts/options and Bangla feedback.
- Cumulative quiz XP saved locally on the device using Android preferences.
- Searchable starter list of 20 Greek cities with Greek, English and Bangla names.
- Basic Help Center topic entry points and a common Greek help phrase.
- No account or personal-data collection in this starter.

## Still required before a real public release
- Expand and professionally review the vocabulary and structured lesson sequence; add lesson completion, levels, streaks and a larger question bank. Quiz XP is now saved locally, but full learner progress is not implemented.
- Verify every Greek spelling, transliteration and Bengali pronunciation with a qualified speaker; device TTS availability and quality vary.
- Expand My Greece to a complete, maintained city directory and add a real map/GPS experience.
- Build Help Center answers with reliable current transport, accommodation, local-service and emergency sources; show source dates and avoid claiming live data without verification.
- Add photo translation using an appropriate on-device or secure service workflow.
- Add proper accessibility, responsive layouts, automated tests, device testing, crash handling and localization review.
- Create a privacy policy, data inventory, consent flow and security review before any analytics, accounts, ads or payments.
- Implement ads and premium billing only after policy/legal review; no ads or payments are implemented in this starter.
- Create a signed release build, verify APK on real Android devices, and prepare Play Store listing and compliance materials.

## Build status
A debug APK build completed successfully on GitHub Actions for the earlier starter commit. The beginner quiz and local XP persistence have since been changed; the updated commit still needs a fresh successful CI build and device testing. A debug APK is not a Play Store release.

## Privacy and release principles
- Do not collect sensitive information unless strictly necessary and clearly explained.
- Use secure storage and minimal permissions.
- Never claim real-time schedules, prices or availability without checking reliable current sources.
- Test on real Android devices and resolve build/runtime issues before distributing.
