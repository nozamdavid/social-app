# Google Play publication readiness for Caelum Native

**Review date:** 2026-11-28  
**Build reviewed:** `android-native`, package `am.noz.caelum.native` when built with `-PsideBySide=true`

The local `android-native/legal.properties` file currently contains placeholders by design. Production release signing and publication configuration remain gated until the publisher replaces those values and supplies the upload keystore.

This is a publication-readiness audit, not legal advice. The app is a third-party Bluesky/AT Protocol client. Caelum can explain that account hosting, platform moderation, policy enforcement, and most account data processing are performed by the selected PDS, AppView, labelers, and other AT Protocol services. That explanation does not remove Google Play obligations for an app that displays, creates, or links to user-generated content.

## Publication blockers

| Area | Current state | Required action before submission |
|---|---|---|
| Caelum privacy policy | A Caelum-specific draft exists, and the native privacy screen explains Caelum’s client boundary and local data handling. The public URL is publisher-configured through `android-native/legal.properties`. | Publish a stable, public, non-PDF Caelum privacy policy. Name the legal developer and Caelum in the policy. Fill `legal.properties`, then link the same URL in Play Console and inside the app. |
| Data safety | No Play Data safety declaration or repo worksheet was found. | Complete and maintain the Play Data safety form. Include account data, authentication tokens, user content, selected media, optional contacts, device/push identifiers, local storage, and every SDK or service that receives data. |
| Account deletion | `AccountSettingsScreen` requests PDS deletion and now clears local credentials, account-scoped preferences, drafts, search history, feed cache, bookmark index, push preferences, and bookmark snapshots after remote success. | Publish the external deletion resource and enter its URL in Play Console. Test deletion on the submitted signed artifact and document any service-side retention controlled by the PDS. |
| UGC terms acceptance | The composer now presents a recorded first-publish acknowledgement describing the independent-client boundary and the selected service’s terms and community rules. | Replace the placeholder legal configuration with the publisher’s final terms URL and obtain legal approval for the acceptance wording. |
| Moderation disclosures | The app exposes report, block, mute, label, and moderation controls. | Keep these controls in-app. Explain that Bluesky or the selected service operator handles platform moderation and appeals, while Caelum remains the client interface. Do not present Caelum as the moderation authority. |
| Release signing | `release` currently signs with the local debug keystore in `app/build.gradle.kts`. | Configure a real upload key and Play App Signing before production upload. Never publish an APK signed by `debug.keystore`. |
| Developer identity and support | No Caelum legal entity, privacy contact, or public deletion/support URL was found. | Prepare the verified Play developer identity, legal developer name, support email, privacy contact, and public support/deletion pages. |

## Findings from the native project

### Data and SDK inventory for the Play Data safety form

The native Android module declares or handles the following categories.

- **Account and authentication data**. Handle, DID, email/session metadata, access and refresh JWTs. Tokens are stored through the Android Keystore-backed vault. Requests are sent to the selected PDS/AppView.
- **User-generated content**. Posts, replies, profile fields, images, videos, drafts, bookmarks, and moderation/report information are created, displayed, cached, or uploaded by user action.
- **Contacts**. `READ_CONTACTS` is declared and the optional Find Friends feature imports contact data for matching. This needs a specific disclosure, consent flow, retention statement, and deletion path.
- **Photos, videos, and camera**. Camera and Android media permissions are declared. User-selected media can be uploaded to the selected AT Protocol service.
- **Push identifiers**. Firebase Messaging is included. The app registers an FCM token with the Caelum push gateway for authenticated notification delivery. The token and associated DID are data-safety disclosures even though this is not analytics.
- **Local data and diagnostics**. Room, DataStore, image/media caches, drafts, bookmarks, logs, and exported CAR archives are stored locally. The policy should distinguish ephemeral caches from account-associated data.
- **Analytics and advertising**. The native module contains no Firebase Analytics, Sentry, Bitdrift, or ad SDK instrumentation in the reviewed source or release APK. Firebase Messaging remains for push delivery and must be disclosed as a functional service dependency.

### Permissions and platform configuration

The manifest declares `INTERNET`, `ACCESS_NETWORK_STATE`, `POST_NOTIFICATIONS`, `CAMERA`, `READ_CONTACTS`, media-read permissions, storage permissions for older Android versions, and `VIBRATE`. Each permission should be tied to a user-visible feature in the Play declaration and privacy notice. The app declares camera hardware as optional.

The native build targets API 36, which meets the current requirement for new apps and updates after August 31, 2026. Recheck this value at every release because Google changes the target requirement annually.

### User-generated content and moderation

The app already has in-app report-account, report-post, block, mute, label, and moderation-setting paths. Those are important for Google Play’s UGC policy. A disclaimer that Bluesky handles moderation does not replace the client’s reporting and blocking affordances. The app should also make the service boundary clear in its legal copy.

Bluesky’s own Terms state that users can report posts or users through in-app reporting tools and that Bluesky handles complaints and appeals. They also explain that AT Protocol decentralization means account deletion cannot guarantee removal from every other service. Caelum’s policy should link to those operator terms while separately describing Caelum’s local storage, push gateway, support, and client behavior.

### Account deletion and decentralized retention

The in-app flow requests a deletion code and calls `com.atproto.server.deleteAccount` against the account’s PDS. That covers the service-side account operation for supported PDSes. After remote success, the native client clears local credentials, account-scoped preferences, drafts, search history, feed cache, bookmark indexes, push preferences, and bookmark snapshots. Play still requires an external deletion resource. The external resource must explain which data Caelum can delete locally, which data is deleted by the PDS, and which public records may remain on other AT Protocol services or caches.

The deletion flow should be tested for these local artifacts.

1. Keystore access and refresh tokens.
2. Push-gateway registration and FCM token association.
3. Account-scoped preferences and moderation settings.
4. Screen/feed caches, drafts, bookmarks, and search indexes.
5. Exported files and diagnostic logs.

### Play metadata and review access

Prepare these Play Console declarations before the first review.

- Target audience and content, with an age declaration consistent with Bluesky’s minimum-age terms and local law. Do not select children as a target audience unless the app is prepared for Families Policy requirements.
- IARC content rating questionnaire reflecting social networking, user-generated text/media, direct messaging, profanity, harassment, and mature content exposure.
- Ads declaration. The native module has no ad SDK or ad placement in the reviewed build.
- App access instructions. Provide reusable English-language reviewer credentials or a reviewer path that reaches all account-gated features. Explain MFA, email codes, PDS selection, and any account setup steps.
- Data safety and data-deletion answers. Keep these synchronized with the public Caelum privacy policy.
- Developer verification and package registration. Complete the verified developer identity process and register the production package name.
- Store listing identity. Use Caelum branding and clearly state that the app is an independent client. Avoid “official Bluesky” language, Bluesky’s official icon, or store screenshots that imply endorsement without written permission.

## Recommended legal artifact set

The repository still needs a public, versioned publication set.

1. **Caelum Privacy Notice**. Developer identity, contact, data categories, purposes, sharing/service providers, security, retention, local deletion, account deletion, rights requests, children, international transfers, and AT Protocol limitations.
2. **Caelum Terms and Acceptable Use Addendum**. Independent-client status, user responsibility, prohibited uses, account security, reporting/blocking, third-party service terms, and Bluesky operator boundaries.
3. **Account deletion page**. A public page that links to the in-app deletion path and accepts deletion requests when the user cannot use the app.
4. **Support and legal contact page**. Support address, privacy contact, copyright process, and escalation boundaries. Bluesky operator complaints should route to Bluesky’s published support and moderation channels.
5. **Play Data safety worksheet**. A maintained mapping from each collected/shared category to the SDK, endpoint, purpose, optionality, retention, and deletion method.
6. **Reviewer access runbook**. Test account, credentials, MFA instructions, account deletion test instructions, and how to reach reporting, moderation, chat, media, contacts, and push settings.

## Source requirements

- [Google Play User Data policy](https://support.google.com/googleplay/android-developer/answer/10144311). Requires a public in-app and Play-linked privacy policy, developer/contact information, data practices, security, retention, and account deletion where accounts can be created.
- [Google Play account deletion requirements](https://support.google.com/googleplay/android-developer/answer/13327111). Requires in-app and external deletion paths and Data safety deletion answers.
- [Google Play Developer Program policy](https://support.google.com/googleplay/android-developer/answer/18265346). Contains UGC moderation/reporting/blocking, metadata, safety, and policy requirements.
- [Google Play target API requirement](https://developer.android.com/google/play/requirements/target-sdk). New apps and updates submitted after August 31, 2026 must target API 36 or higher.
- [Google Play app access and review preparation](https://support.google.com/googleplay/android-developer/answer/9859455) and [sign-in credential requirements](https://support.google.com/googleplay/android-developer/answer/15748846). Require valid, reusable reviewer access details for gated functionality.
- [Google Play impersonation policy](https://support.google.com/googleplay/android-developer/answer/9888374) and [intellectual property policy](https://support.google.com/googleplay/android-developer/answer/9888072). Require truthful independent-client identity and rights to third-party marks and assets.
- [Google Play target audience and content](https://support.google.com/googleplay/android-developer/answer/9867159) and [content ratings](https://support.google.com/googleplay/android-developer/answer/9898843). Require accurate age-group, ads, and IARC declarations.
- [Bluesky Terms of Service](https://bsky.social/about/support/tos). Describes account deletion, user responsibility, reporting, appeals, and AT Protocol deletion limits.
- [Bluesky Privacy Policy](https://bsky.social/about/support/privacy-policy). Describes Bluesky’s account, content, contact, device, retention, and rights processing.
- [Bluesky Support](https://bsky.social/about/support). Provides official support and legal-request channels.
- [Bluesky Copyright Policy](https://www.bsky.social/about/support/copyright). Provides copyright and trademark reporting procedures.

