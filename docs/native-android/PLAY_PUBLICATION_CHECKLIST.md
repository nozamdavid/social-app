# Google Play publication checklist for Caelum

This checklist prepares the native Android wrapper for Play publication. It is an engineering and submission checklist, not legal advice. Replace the bracketed publisher details in the legal drafts and obtain review from the publisher’s counsel before submission.

## Blocking publisher inputs

- [ ] Legal publisher name and address for the Play developer account.
- [ ] Privacy contact and support contact.
- [ ] Public HTTPS URL for the Caelum Privacy Policy. Google requires an active, publicly accessible, non-geofenced policy URL and an in-app privacy policy link.
- [ ] Public HTTPS URL for account-deletion requests if Play asks for a web deletion mechanism. The app already provides an in-app deletion path for PDS accounts.
- [ ] Publisher-owned domain and HTTPS hosting for the policy, support page, and deletion page.
- [ ] Copy `android-native/legal.properties.example` to `android-native/legal.properties` and fill the publisher identity, contacts, and public URLs before a production build.
- [ ] Play developer account identity verification, payment profile, and signing-key custody.

## Wrapper responsibility boundary

Caelum should describe itself as an independent client or wrapper. The Play listing and legal pages should state that Bluesky Social and the relevant AT Protocol services operate accounts, network services, moderation, enforcement, reports, appeals, server-side retention, and deletion processing. Caelum controls the Android client, local storage, local filtering, app support, and any Caelum-operated notification gateway.

Bluesky’s current Terms say that Developer Applications have their own terms and that Bluesky is not responsible for Developer Application content or practices. Bluesky’s Community Guidelines describe the baseline moderation and appeals responsibility for Bluesky Social. Link both from the app and preserve the distinction in the Caelum terms.

## Play Console declarations

- [ ] App name, short description, full description, screenshots, icon, feature graphic, and support URL use Caelum branding and do not imply that Caelum is the official Bluesky app.
- [ ] App access instructions provide a test account or reviewer path for signed-in features, with credentials handled through Play Console’s private app-access fields.
- [ ] Complete the Data safety form from the release artifact and every included SDK. Include account identifiers, authentication/session information, user-generated content sent to services, app activity used for requested features, push token handling, local storage, and any contact/media/camera access actually shipped.
- [ ] Complete and sign off the maintained [Data Safety worksheet](PLAY_DATA_SAFETY_WORKSHEET.md) against the submitted AAB.
- [ ] Declare that the app has no ads if that remains true for the release.
- [ ] Complete content rating, target audience, news/social declarations, and child-safety questions. Do not select a child-directed audience unless the product is redesigned and reviewed for Families requirements.
- [ ] Complete account deletion questions. Because Caelum supports account creation or sign-in, provide the in-app deletion path and the public web deletion path requested by Play, and explain server-side retention controlled by the PDS.
- [ ] Complete the developer verification and package-registration requirements applicable to the target markets.
- [ ] Verify target SDK 36, release signing, AAB generation, version code increments, 16 KB page-size compatibility, and native-library declarations before upload.

## Data and SDK inventory for the native build

- Android Keystore-backed session credentials.
- Preferences and local account-scoped settings.
- Room drafts, search history, feed cache, and searchable bookmark index.
- Coil image cache and downloaded media selected by the user.
- FCM token and push registration metadata when push is enabled.
- Firebase Cloud Messaging. No Firebase Analytics, Sentry, Bitdrift, product metrics, or behavioral analytics are included in the native build audit.
- Camera, media, contacts, notification, and network permissions. Remove any permission whose feature is not included in the submitted artifact.

## Required product checks before submission

- [ ] Privacy Policy and Terms open from About on a clean install and from the Play URLs.
- [ ] Account deletion removes local credentials, drafts, search history, feed cache, bookmark index, local preferences, and push registration after remote deletion succeeds.
- [ ] Report, block, mute, label, and appeal links route to the relevant service. Error states explain that service operators handle moderation and appeals.
- [ ] No upstream OTA endpoint or upstream telemetry endpoint is active in the submitted native artifact.
- [ ] Push registration, token rotation, logout, account switching, notification permission denial, and notification taps are tested on the signed release. Do not advertise push until sender authorization and delivery are proven.
- [ ] App links and custom schemes use Caelum-owned identity where applicable. Do not claim verified ownership of `bsky.app` without the domain owner’s association file.
- [ ] The Play AAB is tested on supported phones and tablets, offline startup, account deletion, upgrade, backup/restore, media upload, reporting, and deep links.

## Official sources

- [Google Play User Data policy](https://support.google.com/googleplay/android-developer/answer/10144311)
- [Google Play account deletion requirements](https://support.google.com/googleplay/android-developer/answer/13327111)
- [Google Play Data safety](https://support.google.com/googleplay/android-developer/answer/10787469)
- [Google Play app-content preparation](https://support.google.com/googleplay/android-developer/answer/9859455)
- [Bluesky Privacy Policy](https://bsky.social/about/support/privacy-policy)
- [Bluesky Terms of Service](https://bsky.social/about/support/tos)
- [Bluesky Community Guidelines](https://bsky.social/about/support/community-guidelines)

