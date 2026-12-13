# Dancuk — Android AdMob Rewarded Ads

A native Android (Kotlin) starter app that integrates Google Mobile Ads SDK and displays a Rewarded Ad only after the user taps the watch button.

## AdMob configuration

The app is configured with the App ID and Rewarded Ad Unit ID supplied for this project:

- App ID: configured in `app/src/main/AndroidManifest.xml`
- Rewarded Ad Unit ID: configured in `app/src/main/java/id/dancuk/rewarded/MainActivity.kt`

Keep these IDs private to this project. Do not publish screenshots or logs containing account credentials.

## Important AdMob policy notes

- Ads are user-initiated; the app does not autoplay or loop ads.
- The next ad is requested after the previous full-screen ad is dismissed, and the user must tap again to view it.
- Never click your own ads, ask others to click them, or generate artificial/repeated impressions. This can be treated as invalid traffic and may lead to ad serving limits or account action.
- A newly created ad unit may take up to about an hour to begin serving. Availability is not guaranteed; no-fill can occur.
- Follow Google's current AdMob policies, consent/privacy requirements, and Play policy before distribution.
- This starter does not provide cash payouts or a redeemable points wallet.

## Open in Android Studio

1. Open this repository in Android Studio.
2. Use JDK 17 and allow Gradle sync to finish.
3. Run the `app` configuration on a test device.
4. Verify the app behavior and policy compliance before release.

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

This is a starter implementation; it has not yet been built or tested in Android Studio.
