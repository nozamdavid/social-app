# Play Data Safety worksheet for Caelum Native

This worksheet is based on the native Android module and its release dependencies. Verify every row against the exact AAB and Play Console questionnaire before submission.

| Data category | Collected/shared | Purpose | Optional | Local deletion / retention | Play form notes |
|---|---|---|---|---|---|
| Account identifiers | Collected from the signed-in service and stored locally | Account sign-in, switching, requests, notifications | Sign-in is optional for public browsing | Removed by account removal cleanup | Account info or personal identifiers, depending on Play’s category wording |
| Authentication information | Collected and stored in Android Keystore-backed encrypted storage | Keep the account session authenticated | Only when the user signs in | Removed after account removal or sign-out cleanup | Authentication information, encrypted in transit and at rest |
| Email address | Received from the PDS account response | Account settings, deletion-code and recovery flows | Only for accounts that provide it | Local account record removed after deletion | Personal info |
| User-generated content | Sent when the user publishes, replies, messages, uploads, reports, or edits | Provide the requested AT Protocol action | User action | Server-side deletion is controlled by the PDS/service | Photos/videos, messages, other user content |
| Photos and videos | Accessed when the user chooses media or uses camera features | Attach media to posts or profile actions | Feature and permission optional | Temporary import/cache files are local | Photos and videos, user-initiated |
| Contacts | Accessed by the optional Find Friends flow | Contact matching | Optional permission and feature | Do not retain beyond the matching flow unless the service does | Contacts, disclose purpose and sharing precisely |
| Push token | Shared with the configured push gateway and Firebase Messaging path | Deliver notifications | Optional permission and setting | Unregistered on logout/removal where delivery succeeds; local association removed on account deletion | Device or other identifiers, functional push service |
| App activity | Search history, drafts, bookmarks, feed selections | Provide local features and restore user state | Feature-dependent | Cleared by account deletion cleanup or app data clear | App activity, local-only unless explicitly synced |
| Diagnostics | Only when the user explicitly submits diagnostics or support information | Support and troubleshooting | Optional | Retained according to publisher support policy | Declare only what the submitted artifact actually sends |

## SDK and endpoint review

- Firebase Messaging is included for push delivery.
- No Firebase Analytics, Sentry, Bitdrift, advertising, or product-analytics SDK was found in the native artifact audit.
- Coil, Media3, ML Kit, Room, DataStore, and AndroidX are included for app functionality. Review each dependency’s own data disclosures before final submission, especially ML Kit features.
- PDS, AppView, relay, labeler, media, chat, and push endpoints vary by account and configuration. The privacy policy must explain that those service operators receive data necessary for the requested action.

## Evidence to capture before submission

- Release AAB dependency and merged-manifest inventory.
- Permission prompts and the feature that triggers each permission.
- Account deletion test showing local token, draft, search, bookmark, feed-cache, and push-registration cleanup.
- Signed release network capture or endpoint audit showing no undisclosed analytics or OTA endpoint.
- Data Safety answers saved with the date, artifact version, and reviewer initials.

