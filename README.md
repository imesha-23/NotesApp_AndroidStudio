# NotesApp – Android Mini Project

**Student Name and Index**: 11350 H M I L Jayathilake  
**Course:** Mobile Application Development (SEN4302)  
**Objective:** Create a simple Android application to manage personal tasks/notes demonstrating UI design, data persistence, state management, and secure coding awareness.


## Mobile App Description

NotesApp is a simple Android application that allows users to:

- Add new tasks/notes with title and description.
- View all saved tasks in a list (RecyclerView).
- Delete tasks or mark them as completed.
- Data is persisted locally using **Room database**.
- UI state is preserved on screen rotation using **ViewModel**.

This app focuses on clarity and usability over complex animations. It uses Material Design guidelines for consistent colors and spacing.


##  Screenshots

**Main Screen**





**Add Note Screen**




**RecyclerView Item Example**



*(Screenshots should be placed in `app/src/main/res/screenshots/` folder)*


## Features

- **Add Task/Note** – Enter title and description, save to database.
- **View List of Tasks** – RecyclerView displays tasks in descending order.
- **Delete Task** – Delete button on each task item.
- **Mark Completed** – Checkbox toggles task completion status.
- **Persist Data Locally** – Using Room database, data remains after app restart.
- **State Management** – ViewModel preserves UI state during configuration changes.


## Technical Details

- **Language:** Kotlin  
- **Minimum SDK:** 26  
- **Architecture:** MVVM (Model-View-ViewModel)  
- **Database:** Room (SQLite abstraction)  
- **UI Components:** RecyclerView, FloatingActionButton, EditText, Button, CheckBox  
- **Libraries/Dependencies:**
  - AndroidX Core, AppCompat
  - Material Design
  - Room
  - ViewModel & LiveData (lifecycle-viewmodel-ktx, lifecycle-livedata-ktx)
  - Kotlin Coroutines

---

## Secure Coding Practices

1. **Input Validation:** Prevent empty titles when adding tasks.  
2. **Data Storage Considerations:** Sensitive data is never hard-coded; Room database handles local persistence securely.



## Project Structure
app/src/main/java/com/example/notesapp/
├── MainActivity.kt
├── AddNoteActivity.kt
├── data/
│ ├── Task.kt
│ ├── TaskDao.kt
│ └── AppDatabase.kt
├── repository/
│ └── TaskRepository.kt
├── viewmodel/
│ └── TaskViewModel.kt
└── adapter/
└── TaskAdapter.kt

res/layout/
├── activity_main.xml
├── activity_add_note.xml
└── item_task.xml

res/drawable/
├── ic_add.xml
└── ic_delete.xml 


##  Design Choices

- **Room Database** – Easy, structured local persistence.  
- **ViewModel + LiveData** – Maintains UI state, updates RecyclerView automatically.  
- **RecyclerView** – Efficient scrolling and task display.  
- **Vector Drawables** – `ic_add` and `ic_delete` icons for scalability and clarity.  
- **LinearLayout + Material Design** – Clean UI with consistent spacing, colors, and readability.


##  How to Run

1. Clone or unzip project into Android Studio.  
2. Make sure Kotlin, Android SDK, and required dependencies are installed.  
3. Sync Gradle files.  
4. Build and run on an emulator or physical device (minimum API 26).  
5. Add tasks, toggle completion, and delete tasks to test functionality.



##  Notes

- No internet connection or backend required.  
- All data is stored locally using Room.  
- No fancy animations; focus is on usability and simplicity.
