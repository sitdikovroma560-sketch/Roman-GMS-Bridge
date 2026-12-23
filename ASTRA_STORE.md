# Astra Store — project branch

This branch is the isolated development track for **Astra Store**. The default `main` branch remains the separate Roman GMS Bridge project.

## Starting point

Astra Store is being developed from the current official Aurora Store source, not from a new imitation of the Play Store UI:

- Upstream: https://gitlab.com/AuroraOSS/AuroraStore
- Baseline: Aurora Store 4.8.6
- License: GPL-3.0-or-later
- Android project language: Kotlin

The first automated workflow builds an unmodified upstream debug APK as a baseline. That APK is a build check only: it still identifies itself as Aurora Store and is **not** the branded Astra Store release.

## Product goals

1. Search the Google Play catalogue and show app details.
2. Download and install compatible app packages through Android's package installer.
3. Track installed apps and available updates.
4. Add clear Huawei / no-GMS compatibility information.
5. Research a separate, honest Android API compatibility layer. The store itself cannot replace Google Play Services or grant system privileges to other apps.

## Important upstream limitations

Aurora Store uses an unofficial, reverse-engineered interface to Google Play. Google-side changes can break it. Its upstream documentation lists limits including paid app downloads/updates and Play Asset Delivery. Astra Store must preserve these limits in its UI rather than promising unsupported functionality.

## Licensing and attribution

Astra Store is a derivative of GPL-3.0-or-later software. Before distributing modified builds, preserve upstream copyright notices, include the applicable license and make the corresponding source available under the GPL. Do not reuse Aurora's signing key or claim affiliation with Google or Aurora OSS.

## Device target

Initial compatibility target: Huawei Y8p (AQM-LX1), EMUI 12.0.0.226, Android 10 / API 29.

No firmware changes, root access, bootloader changes, or removal of GBox/microG are part of the initial store build.
