<p align="center">
  <img src="https://img.shields.io/github/release/timur-code-guy/nextdnsmanager.svg?logo=github&label=GitHub%20Build&style=for-the-badge" alt="GitHub Build">
  <img src="https://img.shields.io/github/actions/workflow/status/timur-code-guy/nextdnsmanager/deploy.yml?label=Deployment%20Pipeline&style=for-the-badge" alt="Deployment">
  <img src="https://img.shields.io/github/actions/workflow/status/timur-code-guy/nextdnsmanager/test-dev.yml?label=Development%20Testing&style=for-the-badge" alt="Development Testing">
  <img src="https://img.shields.io/librariesio/github/timur-code-guy/nextdnsmanager?label=Dependencies&style=for-the-badge" alt="Dependencies">
  <img src="https://img.shields.io/github/issues/timur-code-guy/nextdnsmanager?label=GitHub%20Issues&style=for-the-badge" alt="GitHub Issues">
  <img src="https://img.shields.io/github/issues-pr/timur-code-guy/nextdnsmanager?label=GitHub%20Pull%20Requests&style=for-the-badge" alt="GitHub Pull Requests">
</p>

<p align="center">
  <img src="icons/web/icon-192.png" alt="NextDNS Manager Icon" width="96">
  <br>
  <a href="https://github.com/timur-code-guy/nextdnsmanager">
    <img src="https://img.shields.io/badge/Get%20it-on%20GitHub-181717?logo=github" alt="Get it on GitHub" height="48">
  </a>
</p>

<p align="center">
  <img src="icons/web/readme-screenshot.png" alt="Screenshot of NextDNS Manager" width="250">
</p>

# NextDNS Manager

NextDNS Manager is an Android application that simplifies managing your [NextDNS](https://nextdns.io) configuration. NextDNS is a cloud-based DNS filter and firewall designed to protect your home, family, and online privacy. With NextDNS Manager, you can effortlessly control your NextDNS settings to ensure a safer and more secure digital experience.

**Compatible with any Android device running Android 12L or later.**

> **Note:** NextDNS Manager is a completely open-source project and is not officially affiliated with NextDNS.

> **Fork notice:** This repository is a fork maintained by Timur (timur-code-guy), a second developer on this project. The original project owner is Matt (DoubleAngels).

---

## Table of Contents

- [Features](#features)
- [Installation](#installation)

  - [Which installation method should I use?](#which-installation-method-should-i-use)
  - [Manual Installation](#manual-installation)

- [FAQ](#faq)

  - [Are you associated with NextDNS? Is this an official app?](#are-you-associated-with-nextdns-is-this-an-official-app)
  - [What happened to the official NextDNS app?](#what-happened-to-the-official-nextdns-app)
  - [What features won't be able to be added to this app since it's not official?](#what-features-wont-be-able-to-be-added-to-this-app-since-its-not-official)
  - [Is this app secure? Can you access my account or view my DNS queries?](#is-this-app-secure-can-you-access-my-account-or-view-my-dns-queries)
  - [I am new to using NextDNS and I don't understand how to use it, can you teach me?](#i-am-new-to-using-nextdns-and-i-dont-understand-how-to-use-it-can-you-teach-me)
  - [Why does my update fail?](#update-failed)
  - [I have multiple versions of NextDNS Manager on my phone after the 5.5.0 update!](#multiple-versions)
  - [Why doesn't the app support Android versions before 12L?](#supported-android-versions)
  - [Will you bring back support for older Android versions?](#add-supported-android-versions)
  - [I've read all of this and still have a question, what now?](#ive-read-all-of-this-and-still-have-a-question-what-now)

- [Reporting Issues & Feedback](#reporting-issues--feedback)
- [Contributing](#contributing)
- [Security Policy](#security-policy)
- [Privacy & Terms](#privacy--terms)
- [Donations](#donations)
- [License](#license)

---

## Features

- **Intuitive Interface:**  
  Enjoy a user-friendly experience enhanced with dark mode, dynamic/themed icons, and support for 14 languages.

- **Comprehensive Configuration Management:**  
  Easily manage your NextDNS settings including filtering modes, blocklists, and whitelists.

- **Real-Time Statistics:**  
  Monitor DNS queries, blocked requests, and security events as they happen.

- **Enhanced Security and Privacy:**  
  Benefit from NextDNS' robust filtering capabilities to safeguard your online activities.

- **Single Standard Build:**
  Download the standard build from this fork's GitHub Releases.

---

## Installation

### Which installation method should I use?

Download the standard APK from this fork's GitHub Releases:

- **Manual APK Sideload:** Ideal for users who prefer full control over updates.

> All distribution channels use the same build. The app has no push-message, crash-reporting, analytics, or telemetry SDKs.

### Update Availability Comparison

| Method             | Update Availability |
| ------------------ | ------------------- |
| **GitHub Releases** | When a new release is published |

### Manual Installation

Download the latest APK directly from the [GitHub Releases page](https://github.com/timur-code-guy/nextdnsmanager/releases).

Each release includes one APK file: `app-release.apk`.

---

## FAQ

Please read this list completely **before** you open an issue or your issue may be closed.

### <a id="are-you-associated-with-nextdns-is-this-an-official-app"></a>Are you associated with NextDNS? Is this an official app?

No, this is **not** an official app and I have no ties at all to NextDNS. Unfortunately, this means that the addition of certain features won't be possible. Read more about this below.

### <a id="what-happened-to-the-official-nextdns-app"></a>What happened to the official NextDNS app?

The official app appears to have been taken down. Apps can be removed or unlisted for a number of reasons, including policy violations or requests from their developers. Since I'm not affiliated with the developers, I'm not sure why this happened or if/when the official app will return.

### <a id="what-features-wont-be-able-to-be-added-to-this-app-since-its-not-official"></a>What features won't be able to be added to this app since it's not official?

Unless NextDNS/Android make major changes, there are a few features that won't be able to be added. These include:

- Toggle on/off of NextDNS protection, through quick toggles and other means. This is a limitation of Android.
- Connecting through a VPN to NextDNS as was available in the official app. Since I don't have access to official infastructure, there is no VPN server available to facilitate a connection to.
- Changes (additions, removals, edits) to block lists or any of the parental control features.
- Addition of NXEnhanced-like features. The developer of that project ceased development after attempting to work with NextDNS and receiving no response.
- Changes (additions, removals, edits) of NextDNS payment methods.
- Changing of core features or functionality of NextDNS.

### <a id="is-this-app-secure-can-you-access-my-account-or-view-my-dns-queries"></a>Is this app secure? Can you access my account or view my DNS queries?

This is one of the benefits of open source! Anyone can look at all the code and verify how the app handles data. NextDNS Manager provides a way to access the official dashboard on the go. Unlike the upstream project, this fork removes Sentry crash reporting and Firebase Cloud Messaging. It includes no analytics, crash-reporting, or telemetry SDKs and does not send telemetry to the fork maintainer. The app's own network requests support NextDNS features or links opened by the user. Pages displayed within the WebView may make their own requests, which are governed by the respective service's privacy policy.

### <a id="i-am-new-to-using-nextdns-and-i-dont-understand-how-to-use-it-can-you-teach-me"></a>I am new to using NextDNS and I don't understand how to use it, can you teach me?

Because NextDNS support and communication from the developers is lacking, I am happy to try and help any users that open an issue. For simple setup/configuration questions or specific questions about this app and its features, I will do whatever I can to help users get to a point where their configuration is working.

I also recommend the r/nextdns community on Reddit; there are many knowledgeable people who can help as well.

### <a id="update-failed"></a>Why does my update fail?

Android only allows in-place app updates when the new APK is signed with the **same certificate** as the version already installed. This fork is distributed through its GitHub Releases, which uses its own signing key:

| Install / update source | Signing key |
| ----------------------- | ----------- |
| [This fork's GitHub Releases](https://github.com/timur-code-guy/nextdnsmanager/releases) (`app-release.apk`) | Fork maintainer upload key |

An APK signed with a different key cannot update this installation in place. This is expected Android behavior, not an app bug.

**How to fix it:**

1. Download `app-release.apk` from [this fork's GitHub Releases](https://github.com/timur-code-guy/nextdnsmanager/releases).
2. If Android rejects the update because its signing key differs, uninstall the existing app and install this fork's APK. You may need to sign in to NextDNS again afterward.

### <a id="multiple-versions"></a>I have multiple versions of NextDNS Manager on my phone after the 5.5.0 update

If you see multiple versions of the app on your device after updating to 5.5.0, open an issue in [this fork's repository](https://github.com/timur-code-guy/nextdnsmanager/issues).

### <a id="supported-android-versions"></a>Why doesn't the app support Android versions before 12L?

Android apps rely on API calls to interact with the operating system. Each new Android release introduces additional capabilities, which the app takes advantage of to enhance functionality, privacy, and security. Older Android versions lack support for these improvements, making them incompatible with the app's implementation.

### <a id="add-supported-android-versions"></a>Will you bring back support for older android versions?

No. The app is moving forward, not backward.

### <a id="ive-read-all-of-this-and-still-have-a-question-what-now"></a>I've read all of this and still have a question, what now?

Please open an [issue in this fork](https://github.com/timur-code-guy/nextdnsmanager/issues).

---

## Reporting Issues & Feedback

If you encounter any issues or have suggestions to enhance NextDNS Manager, please take the following steps:

1. Check the [FAQ](#faq) section above for common questions.
2. Open a new [GitHub Issue](https://github.com/timur-code-guy/nextdnsmanager/issues/new/choose) with a detailed description.

_Please note that contributions and responses may take time as this project is maintained in my free time._

---

## Contributing

Interested in contributing? Please review the [Contributing Guidelines](CONTRIBUTING.md) to learn how you can help improve NextDNS Manager.

---

## Security Policy

Learn about my [Security Policy](SECURITY.md) for reporting vulnerabilities and keeping your data safe.

---

## Privacy & Terms

- [Privacy information](https://github.com/timur-code-guy/nextdnsmanager#is-this-app-secure-can-you-access-my-account-or-view-my-dns-queries)
- [NextDNS Terms and Conditions](https://help.nextdns.io/terms)

---

## Donations

Donations are completely optional but always appreciated.  
[Donate Here](https://donate.stripe.com/4gw8yhbvH0mg6SQ7ss)

---

## License

NextDNS Manager is released under the [GPLv3 License](LICENSE).

---

I hope you enjoy using NextDNS Manager. Happy managing!
