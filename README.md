# x-url - URL Query Parameter Stripper

A minimal (10kb) Android app that removes query parameters from shared URLs.

## What it does

- Appears as a share target for URLs
- When you share a URL x-url, it:
    - Strips everything after the "?"
    - Copies the cleaned URL to clipboard
    - Opens share menu with the cleaned URL
    - (For non-URL content, it does nothing)

**Example:**

Share: `https://example.com/page?utm_source=twitter&ref=123`
Result: `https://example.com/page`

## Usage

1. Install the app.
2. Share any URL from any app.
3. Select "x-url" from the share menu.
4. The cleaned URL is copied to clipboard and the share menu reopens.

## Install to phone

1. Open the project in Android Studio.

2. Connect your Android phone via USB.

3. Enable USB debugging in phone's Developer Options.

4. Click the green Run button (▶) in Android Studio.

5. App installs and launches automatically.

NOTE: There is no app icon, but it will now appear in the sharing menu. You can test that the installation was successful by copying a url with a query parameter and sharing this to x-url.

## Uninstall from phone

Open the Settings -> Apps -> See all apps -> x-url -> Uninstall.

## Release APK

Release APK is at: `app/release/app-release.apk`

## License

MIT
