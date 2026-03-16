# Category - Task Manager (Base Version)

  **Catgory** is a simple and efficient task management application built with **Jetpack Compose**. This initial version focuses on the core of the application: allowing users to organize their daily tasks through a robust architecture and a responsive interface.


<div align="center">
  
| Demo |
| :---: |
|<img width="421" height="865" alt="image" src="https://github.com/user-attachments/assets/e2afece3-8767-4bbe-b935-5d911dd5ddc5" /> | 
</div>

## 🚀 Main Features

* **Task CRUD:** Create, read, update and delete tasks locally.
* **Expandable Interface:** The details of each task are revealed using an animated card (`ExpandableTaskCard`). Day and night mode and minimalist style.
* **Task Status:** Marks tasks as completed or pending with a single click, with immediate visual update.
* **Local Persistence:** Complete integration with **Room Database** so that your data is not lost when closing the app.
* **Intuitive Gestures:** Support for "SwipeToDelete" in the task list.
* **Categories:** To make it easier to filter tasks.

## 🛠️ Technology Stack

* **Language:** [Kotlin](https://kotlinlang.org/)
* **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Declarative architecture).
* **Database:** [Room](https://developer.android.com/training/data-storage/room) (SQLite abstraction).
* **Architecture:** MVVM (Model-View-ViewModel).
* **Dependency Injection:** Manual (via `AppContainer`).
* **Asynchrony:** Kotlin Coroutines & Flow.

## 🏗️ Application Architecture

The project follows the principles of the **Android Architecture Guide**:

1. **UI Layer:** Components that react to the state exposed by the ViewModel.
2. **DomainLayer:** The `ViewModel` manages state logic and transforms data from the DB to the UI.
3. **Data Layer:** A Repository communicating with the Room DAO.

---

## 📦 Installation and Configuration

1. Clone this repository:
```bash
git clone https://github.com/Madu-SD-Oliveira/Catgory.git

```


2. Open the project in **Android Studio (Ladybug or higher)**.
3. Synchronize the project with Gradle.
4. Run the application on an emulator with API 24 or higher.


**Developed with ❤️ using Jetpack Compose.**
