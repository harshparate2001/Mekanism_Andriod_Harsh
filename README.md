# Notes App

This is a simple notes-taking app for Android, built with an MVVM architecture.

## Architecture

The app follows the MVVM (Model-View-ViewModel) architecture pattern.

- **Model**: The `Note` data class represents the data.
- **View**: The `MainActivity` and `AddEditNoteActivity` classes, along with their corresponding XML layouts, are responsible for the UI.
- **ViewModel**: The `NotesViewModel` class holds the business logic and exposes data to the View through LiveData.

## Folder Structure

- `data`: Contains the `Note` data class.
- `ui`: Contains the activities (`MainActivity`, `AddEditNoteActivity`).
- `viewmodel`: Contains the `NotesViewModel`.
- `adapter`: Contains the `NoteAdapter` for the RecyclerView.