# Dancuk — AdMob Rewarded Ads Demo

A minimal native Android (Kotlin) sample showing an **opt-in Rewarded Ad** flow with Google's official test ad units.

## Important policy and safety notes

- This project is a learning/demo app and uses Google's **test App ID and test rewarded-ad unit ID**.
- It does not autoplay ads, loop ads, force repeated views, or reward users for invalid/artificial impressions.
- A user must choose to tap the button. The next test ad is loaded after the current ad is dismissed.
- Never click your own live ads or use test ads to generate revenue.
- This demo does not implement cash payouts or a redeemable-points system.
- Any future production publishing or monetization must be reviewed and handled by an eligible adult account holder in accordance with current AdMob requirements, privacy rules, and consent obligations.

## Open in Android Studio

1. Open this repository in Android Studio.
2. Let Gradle sync complete (JDK 17 is required).
3. Run the `app` configuration on an Android device or emulator.
4. The app uses Google's official test ads; no personal AdMob account is needed for this demo.

## Project structure

```
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/id/dancuk/rewarded/MainActivity.kt
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Dependencies

- Android Gradle Plugin 8.7.3
- Kotlin Android plugin 2.0.21
- Google Mobile Ads SDK 23.6.0

This repository contains a starter implementation. Build and test it in Android Studio before distributing.
