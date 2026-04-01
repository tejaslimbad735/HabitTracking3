# HabitTracking3

A powerful Android application designed to help users build and maintain positive daily habits through intuitive tracking, smart reminders, and insightful analytics.

## 📋 Features

- **Habit Tracking**: Create, track, and manage your daily habits with ease
- **Smart Reminders**: Set exact time notifications to stay on track with your goals
- **Dashboard Analytics**: View comprehensive statistics and progress reports for your habits
- **Calendar View**: Visualize your habit completion history in a calendar format
- **Habit Suggestions**: Get AI-powered suggestions to help improve your habit-building journey
- **Personal Notes**: Add detailed notes to each habit for better context and motivation
- **Detailed Habit View**: Access comprehensive information about individual habits
- **Local Data Storage**: All your data is stored securely on your device
- **Modern UI**: Clean and intuitive user interface built with Material Design

## 📸 Screenshots

### Home Screen
<img src="screen%20short/home.png" alt="Home Screen" width="250" height="500"/>

The main home screen displays your list of daily habits. Easily add new habits and track your progress at a glance.

### Habit Tracking
<img src="screen%20short/HabitHome.png" alt="Habit Home" width="250" height="500"/>

View all your habits with their current status. Check off completed habits and see your progress for the day.

### Dashboard & Analytics
<img src="screen%20short/DashBoard.png" alt="Dashboard" width="250" height="500"/>

Access comprehensive analytics and statistics showing your habit completion rates, trends, and performance metrics over time.

### Set New Habit
<img src="screen%20short/setHabit.png" alt="Set Habit" width="250" height="500"/>

Create new habits with custom details. Set descriptions, categories, and other parameters to get started with your new habit.

### Set Timing & Reminders
<img src="screen%20short/setTiming.png" alt="Set Timing" width="250" height="500"/>

Configure reminder times for your habits. Set exact alarm times to ensure you never forget your daily habits.

### Suggested Habits
<img src="screen%20short/suggestedHabits.png" alt="Suggested Habits" width="250" height="500"/>

Get personalized habit suggestions to help you build a better lifestyle. Explore new habits recommended based on common goals.

### Dark Mode Support
<img src="screen%20short/DarkMode.png" alt="Dark Mode" width="250" height="500"/>

Enjoy the app with dark mode support for comfortable viewing in low-light environments. Easy on the eyes during nighttime use.

---

## 🎯 Key Activities

- **MainActivity**: Main entry point with habit list management
- **DashboardActivity**: View analytics and progress statistics
- **HabitDetailsActivity**: Detailed view and management of individual habits
- **SuggestionsActivity**: Browse personalized habit suggestions
- **NotesActivity**: Add and manage notes for your habits

## 📱 Requirements

- **Minimum SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 15 (API 36)
- **Java Version**: Java 11 or higher
- **Permissions**:
  - `SCHEDULE_EXACT_ALARM`: For precise reminder notifications
  - `POST_NOTIFICATIONS`: For sending habit reminders

## 🚀 Installation

### Prerequisites
- Android Studio (latest version)
- Gradle 8.0 or higher
- Java Development Kit (JDK) 11+

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/HabitTracking3.git
   cd HabitTracking3
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory and select it

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run the application**
   - Connect an Android device or start an emulator
   - Click "Run" or press `Shift + F10`

## 📦 Dependencies

- **AndroidX AppCompat**: For backward compatibility
- **Google Material Design**: For modern UI components
- **ConstraintLayout**: For responsive layouts
- **JUnit**: For unit testing
- **Espresso**: For UI testing

## 🏗️ Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/habittracking3/
│   │   │   ├── MainActivity.java
│   │   │   ├── DashboardActivity.java
│   │   │   ├── HabitDetailsActivity.java
│   │   │   ├── SuggestionsActivity.java
│   │   │   ├── NotesActivity.java
│   │   │   ├── Habit.java
│   │   │   ├── HabitNote.java
│   │   │   ├── Suggestion.java
│   │   │   ├── DatabaseHelper.java
│   │   │   ├── ReminderBroadcast.java
│   │   │   ├── HabitAdapter.java
│   │   │   ├── DashboardAdapter.java
│   │   │   ├── NotesAdapter.java
│   │   │   ├── SuggestionsAdapter.java
│   │   │   └── CalendarAdapter.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── values/
│   │   │   └── drawable/
│   │   └── AndroidManifest.xml
│   ├── test/ (Unit tests)
│   └── androidTest/ (UI tests)
├── build.gradle
└── proguard-rules.pro
```

## 💾 Data Storage

The application uses SQLite database via `DatabaseHelper` class for persistent local storage of:
- Habits and their metadata
- Completion history
- Personal notes
- Habit suggestions

## 🔔 Reminders

The app uses Android's `AlarmManager` with exact alarm scheduling to deliver timely notifications and keep users motivated to complete their daily habits. Reminders are handled by the `ReminderBroadcast` receiver.

## 🎨 UI/UX

Built with Material Design principles for a modern and intuitive user experience:
- Clean and minimalist interface
- Easy navigation between features
- Visual feedback for user actions
- Responsive design for various device sizes

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork the repository**
2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Commit your changes**
   ```bash
   git commit -m "Add your meaningful commit message"
   ```
4. **Push to the branch**
   ```bash
   git push origin feature/your-feature-name
   ```
5. **Open a Pull Request**

Please ensure your code follows the project's coding standards and includes appropriate tests.

## 📝 Code Standards

- Follow Google's Android code style guidelines
- Use meaningful variable and method names
- Add comments for complex logic
- Write unit tests for new features
- Maintain consistent code formatting

## 🐛 Bug Reports & Feature Requests

Found a bug or have a feature request? Please open an issue on GitHub with:
- Clear description of the issue
- Steps to reproduce (for bugs)
- Expected vs. actual behavior
- Your device and Android version information

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

Your Name/Organization

## 🙏 Acknowledgments

- Android Development Community
- Google Material Design Team
- All contributors and users who provide feedback

## 📞 Support

For questions or support, please:
- Open an issue on GitHub
- Contact: your-email@example.com

---

**Happy Habit Tracking!** 🎯✨

Build better habits, one day at a time.
