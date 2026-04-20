# Take Home Assignment App

This project is a **take-home Android assignment** built using modern Android development practices with Jetpack Compose and MVVM architecture.

---

## 📱 Features

### 🔍 GitHub User Search
- User can enter a GitHub username (userId)
- App fetches and displays:
  - User name
  - User avatar

API used:
https://api.github.com/users/{userId}

---

### 📂 User Repositories
- Fetches public repositories of the user
- Displays:
  - Repository name
  - Repository description
- Shown in a scrollable list

API used:
https://api.github.com/users/{userId}/repos


---

### ⭐ Business Logic
- If a repository has **forks > 5000**:
  - In details screen, repository name color changes to **Red** and a label is displayed:
    ``
    Star Badge User Repo
    ``

---

## 🏗 Architecture

The project follows **MVVM architecture** for clean separation of concerns:

- **UI Layer (Jetpack Compose)**
  - Screens
  - Components

- **ViewModel Layer**
  - UI State management
  - API triggers

- **Data Layer**
  - API service
  - Repository

---

## 🧪 Testing

### ✔ Unit Testing
- API trigger validation

### ✔ UI Testing
- Home screen UI validation
- User input and search interaction testing

Libraries used:
- JUnit
- MockK
- Kotlin Coroutines Test
- Compose UI Testing

---

## 🛠 Tech Stack

### UI
- Jetpack Compose
- Material 3
- Navigation Compose
- Coil (Image loading)

### Networking
- Retrofit
- Gson Converter

### Architecture
- MVVM
- Hilt Dependency Injection
- Kotlin Coroutines + Flow

### Dependency Injection
- Dagger Hilt

### Testing
- JUnit
- MockK
- Compose UI Test
- Espresso

---

## 🚀 How to Run

1. Clone the repository
2. Open in Android Studio 
3. Sync Gradle
4. Run the app on emulator or device

---

## 📌 Notes

- Built using modern Android best practices
- Fully Compose-based UI (no XML)
- MVVM architecture followed

---

## 👨‍💻 Author

Dhruvi Patel - Take-Home Assignment Project