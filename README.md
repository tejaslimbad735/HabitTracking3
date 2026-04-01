# HabitTracking3

HabitTracking3 is an Android app for building better daily routines. It helps users create habits, mark progress, review streaks, set reminders, and keep simple notes in one place.

## Features

- Create and manage daily habits
- Track completion history and streaks
- View progress from a dashboard screen
- Set exact-time reminders for habits
- Add personal notes to each habit
- Browse habit suggestions
- Use the app in light or dark mode
- Store data locally with SQLite

## Screenshots

### Home Screen
<img src="screen%20short/home.png" alt="Home Screen" width="250" height="500"/>

### Habit Tracking
<img src="screen%20short/HabitHome.png" alt="Habit Tracking Screen" width="250" height="500"/>

### Dashboard
<img src="screen%20short/DashBoard.png" alt="Dashboard Screen" width="250" height="500"/>

### Create Habit
<img src="screen%20short/setHabit.png" alt="Create Habit Screen" width="250" height="500"/>

### Reminder Setup
<img src="screen%20short/setTiming.png" alt="Reminder Setup Screen" width="250" height="500"/>

### Suggested Habits
<img src="screen%20short/suggestedHabits.png" alt="Suggested Habits Screen" width="250" height="500"/>

### Dark Mode
<img src="screen%20short/DarkMode.png" alt="Dark Mode Screen" width="250" height="500"/>

## Tech Stack

- Java
- Android SDK
- AndroidX
- Material Components
- SQLite
- Gradle

## Requirements

- Android 7.0+ (API 24)
- Target SDK: API 36
- JDK 11 or newer
- Android Studio with Gradle support

## Permissions

- `SCHEDULE_EXACT_ALARM` for scheduled habit reminders
- `POST_NOTIFICATIONS` for reminder notifications

## Project Structure

```text
app/
|-- src/
|   |-- main/
|   |   |-- java/com/example/habittracking3/
|   |   |   |-- MainActivity.java
|   |   |   |-- DashboardActivity.java
|   |   |   |-- HabitDetailsActivity.java
|   |   |   |-- NotesActivity.java
|   |   |   |-- SuggestionsActivity.java
|   |   |   |-- DatabaseHelper.java
|   |   |   `-- ...
|   |   |-- res/
|   |   `-- AndroidManifest.xml
|   |-- test/
|   `-- androidTest/
|-- build.gradle
`-- proguard-rules.pro
```

## Getting Started

1. Clone the repository:

```bash
git clone https://github.com/tejaslimbad735/habittracking3.git
cd habittracking3
```

2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Build and run the app on an emulator or Android device.

To build from the command line:

```bash
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat build
```

## Main Components

- `MainActivity` manages the main habit list
- `HabitDetailsActivity` shows habit details and history
- `DashboardActivity` displays progress metrics
- `SuggestionsActivity` provides suggested habits
- `NotesActivity` manages note history
- `DatabaseHelper` handles SQLite storage
- `ReminderBroadcast` triggers habit reminders

## Data Storage

The app stores data locally in SQLite, including:

- Habits
- Completion history
- Reminder times
- Note history

## Contributing

Contributions are welcome. If you want to improve the app, feel free to fork the repository, make your changes, and open a pull request.
