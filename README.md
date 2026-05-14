# ComposeContentProviderDemo

A modern Android sample app demonstrating how to use Android ContentProviders with Jetpack Compose.

## Features

- Read phone contacts using ContactsContract
- Access gallery images using MediaStore
- Runtime permission handling
- Jetpack Compose UI
- Navigation Compose
- Coil image loading

## Tech Stack

- Kotlin
- Jetpack Compose
- Navigation Compose
- ContentResolver
- MediaStore
- ContactsContract
- Coil

## Screens

1. Home Screen
2. Contacts Screen
3. Gallery Screen

## ContentResolver Example

### Read Contacts

```kotlin
val cursor = contentResolver.query(
    ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
    null,
    null,
    null,
    null
)
```

### Read Gallery Images

```kotlin
val cursor = contentResolver.query(
    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
    null,
    null,
    null,
    null
)
```

## Permissions Used

```xml
<uses-permission android:name="android.permission.READ_CONTACTS"/>

<!-- Android 13+ -->
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES"/>

<!-- Below Android 13 -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"/>
```

## Purpose

This project demonstrates real-world usage of Android ContentProviders and ContentResolver using modern Android development practices.

