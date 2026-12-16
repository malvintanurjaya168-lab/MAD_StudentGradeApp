# MAD Student Grade App (MADFinalExam)

Android application built with Java and XML for the Mobile Application Development Final Examination (Semester 20261). The app uses Firebase Authentication and Cloud Firestore to manage, filter, and sort student subject grades.

## Student Information
- Name: Malvin Tanurjaya
- Subject: Mobile Application Development
- Repository: https://github.com/malvintanurjaya168-lab/MAD_StudentGradeApp

## Features
- User Registration and Login: Creates accounts and authenticates users via Firebase Authentication with empty-field validation.
- View All Subjects: Retrieves all documents from the Cloud Firestore Subjects collection and displays them in a RecyclerView.
- Filter by Grade: Filters subjects into All, Passed (grades A, B, C), and Failed (grades D, E) using Firestore whereIn queries.
- Sort by Subject Name: Sorts subjects alphabetically from A to Z (Sort Asc) and Z to A (Sort Desc) using Firestore orderBy queries.

## Technologies Used
- Language: Java
- Layout: XML (LinearLayout, EditText, Button, TextView, RecyclerView, CardView)
- Backend: Firebase Authentication and Cloud Firestore

## Project Files
- MainActivity.java: Handles user registration and login.
- ViewSubjectActivity.java: Handles Firestore queries, filtering, and sorting.
- SubjectModel.java: Data model class with subjectName, credit, and grade attributes.
- SubjectAdapter.java: Connects SubjectModel data to the RecyclerView layout.
- activity_main.xml: Login and registration layout.
- activity_view_subject.xml: Subject list, filter, and sort layout.
- subject_item.xml: CardView item layout for each subject.

## Firestore Database Structure
- Collection: Subjects
- Fields: subjectName (string), credit (string), grade (string)

## How to Run
1. Clone the repository and open the project in Android Studio.
2. Place google-services.json inside the app folder.
3. Sync Gradle and run the application on an Android emulator or device.
