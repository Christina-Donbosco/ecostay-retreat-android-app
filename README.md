# EcoStay Retreat – Android App

A native Android application for EcoStay Retreat, an eco-friendly resort. Guests can sign up, browse and book eco-rooms, manage their bookings, join eco activities and read sustainability tips. Authentication and booking data are handled with Firebase.

## Features
- Sign up and log in with email and password (Firebase), with validation and error messages
- Guest dashboard linking to all sections
- Browse rooms and book with room type and check-in/check-out dates
- View, edit and delete bookings
- View and join eco-friendly activities
- Eco tips page
- Logout

## Screenshots
| Login | Dashboard | Rooms |
|---|---|---|
| <img src="screenshots/login.png" width="200"> | <img src="screenshots/dashboard.png" width="200"> | <img src="screenshots/rooms.png" width="200"> |

| Activities | My Bookings | Eco Tips |
|---|---|---|
| <img src="screenshots/activities.png" width="200"> | <img src="screenshots/my-bookings.png" width="200"> | <img src="screenshots/eco-tips.png" width="200"> |

## Tech Stack
Java, Android Studio, XML layouts, Firebase

## How to Run
1. Open the project in Android Studio
2. Create a Firebase project, register the app with package name `com.example.ecostay` and add your own `google-services.json` to the `app/` folder
3. Enable email/password sign-in in Firebase Authentication
4. Run on an emulator or a device with Android 8.0 or higher

## Known Limitations
- Payments, notifications and admin features from the design are not implemented
- `google-services.json` is not included

## About
Developed as an HND Computing & Software Engineering assignment (Mobile Application Development module) at ICBT Campus, Cardiff Metropolitan University.
