# FitTrack - Fitness Tracker (IT133IU Group Project)

Android app (Kotlin + Jetpack Compose) to log workouts, set a weekly goal and follow weekly progress.
Team (5): **Duc (leader)**, **Toan**, **Thinh**, **Thang**, **Long**.

## Features
| # | Feature | What it does |
|---|---------|--------------|
| 1 | Workout log | Add / edit / delete workouts (type, duration, calories, date, notes), search + filter by type |
| 2 | Weekly goal | Set a weekly target (workouts + minutes) and see the progress on Home / Progress |
| 3 | Progress summary | Weekly totals, bar chart per day, previous/next week, streak |
| 4 | Reminders | Daily workout reminder + "goal achieved" notification |

## Tech stack
Kotlin, Jetpack Compose (Material 3), Navigation Compose, MVVM (ViewModel + StateFlow + LiveData),
Room (workouts, goal), DataStore (reminder settings), WorkManager (daily reminder), JUnit 4.

## Architecture (MVVM, package-by-feature)
```
UI (Composable screens)  <-- state (StateFlow / LiveData) --  ViewModel  -->  Repository  -->  Room DAO / DataStore
```
```
com.fittrack
|-- data/            model (Room entities), local (DAOs, AppDatabase), repository, prefs (DataStore)
|-- di/              AppContainer + AppViewModelProvider (manual dependency injection)
|-- navigation/      Routes, NavHost, bottom navigation bar
|-- notification/    NotificationHelper, ReminderWorker, ReminderScheduler, GoalNotifier
|-- feature/
|   |-- workout/     list, add/edit form, validator, calorie estimator   (StateFlow)
|   |-- goal/        GoalViewModel (LiveData), GoalProgressCard
|   |-- progress/    ProgressCalculator, weekly chart, Progress screen   (StateFlow)
|   |-- home/        dashboard                                           (StateFlow)
|   `-- settings/    reminder settings                                   (StateFlow)
`-- ui/              theme, shared components, preview data
```

## Run it
1. Android Studio **Ladybug (2024.2.1) or newer**, JDK 17.
2. `File > Open` the project folder, wait for Gradle sync, run the `app` configuration (emulator API 26+).
3. Unit tests: `./gradlew test` (pure JVM tests, no emulator needed).

## Notifications
* **Daily reminder**: the Settings screen stores the switch and the time in DataStore and asks `ReminderScheduler`
  to enqueue a unique 24-hour `PeriodicWorkRequest` (WorkManager). `ReminderWorker` posts the notification.
  WorkManager is not exact to the minute and may run a little late in battery-saver mode.
* **Goal achieved**: after a NEW workout is saved, `GoalNotifier.checkAndNotify` compares this week's progress
  before and after the workout and notifies only at the moment the goal is reached (once per goal, not on every workout).
* Android 13+ needs the `POST_NOTIFICATIONS` permission; without it both notifications are skipped silently.

## Unit tests
| Test class | Covers |
|------------|--------|
| `WorkoutValidatorTest` | form validation rules (duration, calories, date) |
| `CalorieEstimatorTest` | automatic calorie estimate |
| `ProgressCalculatorTest` | week start, daily totals, weekly summary, goal progress |
| `StreakCalculatorTest` | workout streak |
| `ReminderSchedulerTest` | delay until the next reminder time |
| `GoalNotifierTest` | "goal just achieved" decision |

## Working in the team
* Every member owns specific files (one owner per file, so merges stay clean):

| Member | Owns |
|--------|------|
| Duc (leader) | `data/local`, `data/repository`, `notification/ReminderScheduler`, `notification/GoalNotifier`, Git/PR review, integration |
| Toan | workout add/edit: `WorkoutEditScreen`, `WorkoutEditViewModel`, `WorkoutValidator`, `CalorieEstimator` |
| Thinh | workout list: `WorkoutListScreen`, `WorkoutListViewModel`, `WorkoutItem`; `GoalViewModel` (LiveData); `StreakCalculator` |
| Thang | `ProgressCalculator`, `ProgressViewModel`, `ProgressScreen`, `WeeklyBarChart`, `GoalProgressCard`, `HomeViewModel` |
| Long | `HomeScreen`, `StatCard`, `SettingsScreen`, `SettingsViewModel`, `SettingsDataStore`, `NotificationHelper`, `ReminderWorker` |

* Every unfinished piece of code is marked `// TODO [W1-TOAN-01] ...` = `[week - member - number]`.
  The same IDs are used in the task sheet (`FitTrack_Task_Plan.xlsx`).
* Android Studio: **View > Tool Windows > TODO**, add a filter with pattern `\bTHINH` (or `\bW2-`) to see only your tasks.
* One branch per task: `feature/<name>-<task-id>` (e.g. `feature/toan-W1-TOAN-01`), open a Pull Request into `main`,
  Duc reviews and merges. Commit messages start with the task id: `[W1-TOAN-01] implement WorkoutValidator`.
* Finished a TODO? Delete its comment, update the status in the sheet.
* Do not edit another member's file; if a signature has to change, tell the group first.
