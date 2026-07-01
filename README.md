# 👨‍👩‍👧 Parent Control App

<p align="center">

**An Android application built with Kotlin that demonstrates a parental safety monitoring system using Android Accessibility Services.**

*Designed and developed for educational, research, and learning purposes.*

![Platform](https://img.shields.io/badge/Platform-Android-green)
![Language](https://img.shields.io/badge/Language-Kotlin-purple)
![IDE](https://img.shields.io/badge/IDE-Android%20Studio-blue)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange)
![Status](https://img.shields.io/badge/Status-Completed-success)

</p>

---

# 📖 About The Project

Parent Control App is an Android application that demonstrates how Android Accessibility Services can be integrated into a parental safety solution.

The application consists of two separate user experiences:

- 👨 Parent Portal
- 👦 Child Portal

The child device locally analyzes text entered by the user through Android Accessibility Services. When one of the predefined **high-risk phrases** is detected, the application generates a safety alert and sends only the detected phrase to the paired parent account.

The application **does not transmit normal conversations or every keystroke**, making it a focused educational demonstration of Android accessibility capabilities.

---

# 🎯 Objectives

This project was built to gain hands-on experience with:

- Android Accessibility Services
- Android Permissions
- Kotlin Development
- MVVM Architecture
- Real-time Communication
- Firebase Integration
- Android Notifications
- User Authentication
- Secure Data Handling
- Material Design UI

---

# ✨ Features

## 👦 Child Portal

- Child Login
- Accessibility Service
- Detect predefined risky phrases
- Local phrase processing
- Generate emergency alerts
- Parent pairing
- Lightweight background service
- Modern Material UI

---

## 👨 Parent Portal

- Parent Login
- Receive instant alerts
- View detected risky phrases
- Manage child account
- Real-time notification system
- Safety dashboard

---

# ⚙️ How It Works

```
                Child Device

      User Types Text Anywhere
                 │
                 ▼
      Android Accessibility Service
                 │
                 ▼
     Compare with Risk Phrase List
                 │
      ┌──────────┴──────────┐
      │                     │
 Safe Phrase          Risk Phrase
      │                     │
      ▼                     ▼
 No Action         Create Alert
                           │
                           ▼
                    Firebase Database
                           │
                           ▼
                  Parent Notification
                           │
                           ▼
                  Parent Receives Alert
```

---

# 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Kotlin | Android Development |
| XML | UI Design |
| Android Studio | IDE |
| Firebase Authentication | User Login |
| Firebase Realtime Database / Firestore | Data Synchronization |
| Accessibility Service | Detect Risk Phrases |
| Material Components | UI |
| Notification Manager | Parent Alerts |

---

# 📂 Project Structure

```
ParentControlApp/

│
├── authentication/
├── parent/
├── child/
├── accessibility/
├── notifications/
├── firebase/
├── models/
├── adapters/
├── utils/
├── services/
├── repository/
├── viewmodel/
├── res/
└── AndroidManifest.xml
```

---

# 🚀 Installation

### Clone Repository

```bash
git clone https://github.com/Ak4sh2523/ParentControl.git
```

### Open Project

Open Android Studio

```
File → Open
```

Select the project folder.

### Build Project

```
Gradle Sync
```

Run on an Android device.

---

# 📱 Screens

The application contains:

- Splash Screen
- Login
- Register
- Parent Dashboard
- Child Dashboard
- Alert Screen
- Notification Screen
- Profile
- Settings

---

# 🔐 Privacy Design

Unlike traditional monitoring applications, this project demonstrates a selective alerting mechanism.

✔ Only predefined risky phrases generate alerts.

✔ Normal typing remains on the child's device.

✔ The project focuses on parental safety concepts rather than continuous monitoring.

---

# 🧠 Accessibility Service

The Accessibility Service is used to:

- Observe text input events
- Compare entered text with predefined risk phrases
- Trigger alerts only when necessary
- Demonstrate Android Accessibility APIs

This project serves as an educational implementation of Accessibility Services and Android background components.

---

# 📊 Learning Outcomes

Through this project I learned:

- Android Accessibility Framework
- MVVM Architecture
- Firebase Authentication
- Firebase Database
- RecyclerView
- Kotlin Coroutines
- Android Notifications
- Android Permissions
- Android Lifecycle
- Material Design
- Repository Pattern
- Real-time Database Synchronization

---

# 🔮 Future Enhancements (Planning for far future :) )

- AI-powered phrase detection
- Emergency SOS
- End-to-end encryption
- Location sharing
- Voice risk detection
- Usage analytics
- Screen time monitoring
- Remote device management
- Multi-child support
- Admin dashboard

---

# ⚠ Disclaimer

This project was developed **solely for educational and research purposes** to explore Android Accessibility Services, Kotlin application development, and parental safety concepts.

It is not intended to be used for unauthorized monitoring, surveillance, or any activity that violates user privacy or applicable laws. Any deployment or modification of this application should comply with Android platform policies, local regulations, and must be used only with the informed consent of all users.

---

# 👨‍💻 Developer

## Akash

Android Developer | Kotlin Developer | Frontend Developer

### Skills

- Kotlin
- Android SDK
- Java
- Firebase
- HTML
- CSS
- JavaScript
- React.js

---

⭐ If you found this project interesting, consider giving it a star!
