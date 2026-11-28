# Caelum Privacy Policy

**Draft for publication. Replace bracketed publisher details before release.**

Last updated: [YYYY-MM-DD]

Caelum is an independent Android client for Bluesky and other services that use the AT Protocol. Caelum is not owned or operated by Bluesky Social, PBC. The publisher of Caelum is **[LEGAL PUBLISHER NAME]**, with a privacy contact at **[PRIVACY CONTACT EMAIL OR PUBLIC CONTACT URL]**.

This policy explains data handled by the Caelum application. When you use a Bluesky account or another AT Protocol service through Caelum, that service’s own privacy policy, terms, and moderation rules also apply. Bluesky’s current policies are linked from Caelum’s About screen.

## Data handled by Caelum

Caelum handles the following data to provide the client:

- Account identifiers such as DID, handle, display name, profile details, and the selected service or PDS address.
- Authentication credentials and session tokens. Session tokens are stored in Android Keystore-backed encrypted storage. Caelum uses them to make requests to the service selected by the account.
- Local settings, feed selections, moderation preferences, drafts, search history, bookmark indexes, and cached feed or media data. These remain on the device unless a feature explicitly sends data to a service.
- Content you choose to publish, upload, message, report, bookmark, or otherwise interact with. Caelum sends that content to the selected AT Protocol service so the requested action can occur.
- A Firebase Cloud Messaging registration token and account/service identifiers when notifications are enabled. Caelum sends these to its configured notification registration service so push notifications can be delivered. Push registration is optional and can be disabled in Android or Caelum settings.
- Diagnostics that you explicitly submit through a support or error-reporting action. Caelum does not include advertising analytics or behavioral tracking in the native Android build.

## Services that receive data

Caelum sends requests to the service configured for the account, including a PDS, AppView, relay, labeler, media host, or other endpoint selected by the user or account. Those services control their own processing, retention, moderation, and disclosure practices.

When push notifications are enabled, Caelum also uses its configured push gateway and Firebase Cloud Messaging. The push gateway receives the registration information needed to associate the device with the account’s notification service. It does not receive the account password or private session token from Caelum.

Links, embedded media, external websites, and user-selected infrastructure may collect data under their own policies. Review those policies before using the external service.

## Moderation and user content

Caelum is a client and wrapper. It does not operate Bluesky’s PDS, AppView, relay, labeler, moderation team, account enforcement, or appeals process. Content moderation and account actions are performed by the relevant service operators. Use the in-app report controls and the service’s published support or appeals process for reports about content or accounts.

Caelum applies local display preferences such as blocks, mutes, labels, and content filters. Local filtering does not remove content from the underlying service or change the service’s moderation decision.

## Retention and deletion

Caelum keeps local settings, drafts, search history, bookmark indexes, cached data, and encrypted session credentials until you remove the account, clear the relevant data, uninstall the app, or the data expires under the app’s cache behavior. Account deletion removes the account’s local credentials and account-scoped local data after the remote deletion request succeeds.

Deleting an account from Caelum requests deletion from the account’s PDS. The PDS and other service operators control deletion of server-side posts, messages, media, logs, backups, and legal-retention records. Their retention rules may preserve some information after a deletion request where required or permitted by law.

For a Caelum privacy request, contact **[PRIVACY CONTACT EMAIL OR PUBLIC CONTACT URL]**. For Bluesky account data, content, moderation, or appeals, use the contacts and controls in the Bluesky policies linked in the app.

## Security

Caelum uses Android Keystore-backed storage for session credentials and HTTPS for configured network requests where the service supports it. No internet transmission or storage system can be guaranteed to be completely secure.

## Children

Caelum is not directed to children. The services accessed through Caelum may apply their own age, age-assurance, and child-safety rules.

## Changes

The publisher may update this policy when Caelum’s data handling changes. The published policy will show its effective date and a way to contact the publisher.

