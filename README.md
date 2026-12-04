# 🎵 Music Playlist Management System

<p align="center">
  <b>A Java 8 Console-Based Application Using LinkedList</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-orange?style=for-the-badge&logo=java" />
  <img src="https://img.shields.io/badge/Collection-Framework-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Data%20Structure-LinkedList-green?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Completed-success?style=for-the-badge" />
</p>

---

## 📌 Project Overview

The **Music Playlist Management System** is a console-based Java application designed to manage music playlists using the Java Collection Framework.

Built with **LinkedList**, this application demonstrates efficient song management through insertion, deletion, searching, and traversal operations.

The project follows Object-Oriented Programming principles and uses a menu-driven approach to provide an interactive playlist management experience.

## ✨ Key Features

| Feature | Description |
|---|---|
| ➕ Add Song | Insert songs at the beginning or end |
| 📋 View Playlist | Display all available songs |
| ▶️ Play First Song | Retrieve the first song |
| ⏭️ Play Last Song | Retrieve the last song |
| 🗑️ Remove First Song | Delete the first song |
| 🗑️ Remove Last Song | Delete the last song |
| 🔍 Search Song | Find songs using Song ID |
| ❌ Delete Song | Remove a specific song using Song ID |

## 🛠️ Technology Stack

- **Programming Language:** Java 8
- **Collection Framework:** LinkedList
- **Data Structure:** Doubly Linked List
- **Concepts:** OOP, Encapsulation, Iterator
- **Input Handling:** Scanner
- **IDE:** Eclipse

## 📂 Project Structure

```text
MusicPlaylistManagement/
│
└── src/
    └── com/
        └── music/
            ├── Playlist.java
            ├── PlaylistService.java
            └── PlaylistApp.java
```

## 🧠 Java Concepts Implemented

- LinkedList creation and object storage
- `addFirst()` and `addLast()`
- `getFirst()` and `getLast()`
- `removeFirst()` and `removeLast()`
- `isEmpty()` for collection validation
- Iterator for collection traversal
- `iterator.remove()` for safe deletion
- Encapsulation and constructors
- Separation of business logic and main application logic

## ⚙️ Application Workflow

```text
          START
            |
            v
      Display Menu
            |
            v
       User Choice
            |
     +------+------+
     |      |      |
     v      v      v
    Add   Search  Delete
   Song    Song    Song
     |      |      |
     +------+------+
            |
            v
     Display Playlist
            |
            v
       Continue?
        /     \
      Yes      No
       |        |
       v        v
    Menu      EXIT
```

## 💻 Sample Console Output

```text
========================================
       MUSIC PLAYLIST MANAGEMENT
========================================

1. Add Song at Beginning
2. Add Song at End
3. Display Playlist
4. Play First Song
5. Play Last Song
6. Remove First Song
7. Remove Last Song
8. Search Song
9. Remove Song By ID
10. Exit

Enter your choice: 2

Enter Song ID: 101
Enter Song Name: Tum Hi Ho
Enter Artist Name: Arijit Singh

Song added at end!

----------------------------------------
          CURRENT PLAYLIST
----------------------------------------

Song ID: 101
Song: Tum Hi Ho
Artist: Arijit Singh

----------------------------------------
```

## ⏱️ Time Complexity

| Operation | Complexity |
|---|---|
| Add First / Last | O(1) |
| Get First / Last | O(1) |
| Remove First / Last | O(1) |
| Search Song | O(n) |
| Remove by ID | O(n) |
| Display Playlist | O(n) |

## 🎯 Learning Outcomes

Through this project, I gained practical understanding of:

- Implementing LinkedList in a real-world use case.
- Managing custom objects inside collections.
- Understanding insertion and deletion operations.
- Working with Iterator and collection traversal.
- Applying OOP principles in Java applications.
- Writing clean, modular and maintainable Java code.

## 🚀 How to Run

1. Clone this repository.
2. Import the project into Eclipse IDE.
3. Ensure Java 8 or compatible JDK is configured.
4. Open `PlaylistApp.java`.
5. Run the application and follow the console menu.

## 👨‍💻 Author

**Gautam Kumar Ranjan**

Java Backend Developer

<p>
  <a href="https://github.com/gkranjan">GitHub Profile</a>
</p>

---

<p align="center">
  ⭐ If you find this project useful, consider giving it a star!
</p>
