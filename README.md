# BookStore - Android App

BookStore is a sample Android application that demonstrates the use of modern Android development tools and practices. It's a simple app that allows users to browse a list of books, manage their favorites, and authenticate using Firebase.

This project is built with Kotlin, Jetpack Compose, and Firebase, showcasing a clean, scalable, and modern architecture.

## Features

-   **Authentication Screen**
    -   **Firebase Email/Password Auth**: Secure user registration and login functionality implemented with Firebase Authentication.
    -   **Session Management**: Users are automatically navigated to the home screen after a successful login.
    -   **Logout**: Users can sign out, which securely clears their session.

-   **Home Screen**
    -   **Book List**: Displays a list of books from a dummy data source.
    -   **Navigation**: Tapping on a book navigates the user to its detailed view.

-   **Detail Screen**
    -   **Book Details**: Shows comprehensive details for a selected book, including title, author, genre, and description.
    -   **Add to Favorites**: Users can add or remove books from their personal favorites list.

-   **Favorites Screen**
    -   **User-Specific Favorites**: Displays a list of all books favorited by the currently logged-in user.
    -   **Real-time Updates**: The favorites list updates in real-time as users add or remove items, powered by Firebase Firestore's snapshot listeners.

-   **Offline Support**
    -   **Firestore Caching**: The app gracefully handles offline scenarios by using Firestore's local cache, allowing users to view their favorites even without an internet connection.

## Tech Stack & Architecture

-   **UI**: Built entirely with **Jetpack Compose** for a modern, declarative UI.
-   **Architecture**: Follows the **MVVM (Model-View-ViewModel)** pattern.
-   **Backend**: Utilizes **Firebase** for:
    -   **Authentication**: Email & Password login.
    -   **Database**: **Cloud Firestore** for storing user favorites in real-time.
-   **Navigation**: Handled with **Jetpack Navigation for Compose**.
-   **Asynchronous Programming**: **Kotlin Coroutines and Flow** are used for managing background tasks and data streams.

## Getting Started

To get a local copy up and running, follow these simple steps.

### Prerequisites

-   Android Studio Flamingo or later
-   A configured Firebase project

### Installation

1.  **Clone the repository**
    ```sh
    git clone [https://github.com/your_username/BookStore.git](https://github.com/your_username/BookStore.git)
    ```
2.  **Firebase Setup**
    -   Log in to the [Firebase Console](https://console.firebase.google.com/).
    -   Create a new project.
    -   Add an Android app to your project with the package name `com.readymon.bookstore`.
    -   Enable **Email/Password** authentication in the Authentication section.
    -   Set up **Cloud Firestore** and create a database.
    -   Download the `google-services.json` file and place it in the `app/` directory of the project.
3.  **Build and Run**
    -   Open the project in Android Studio.
    -   Let Gradle sync the dependencies.
    -   Build and run the app on an emulator or a physical device.
