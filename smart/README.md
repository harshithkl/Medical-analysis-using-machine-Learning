# Smart Campus Lost & Found Management System

A menu-driven, console-based Java application designed as an Engineering Java Programming Micro Project (Team Size: 2 Students). The system enables students and staff to report lost and found campus belongings, search records, run multithreaded lost-and-found matching, update recovery status, view statistics, and persist records across sessions.

---

## Features

1. **Report Lost Item** — Registers a lost belonging with an auto-generated ID (`LST-1001`, ...), category, description, last seen location, date lost, and campus contact.
2. **Report Found Item** — Registers a found belonging with an auto-generated ID (`FND-1001`, ...), category, description, location found, finder contact, and deposit desk.
3. **View All Lost Items** — Displays all reported lost items in a clean ASCII table.
4. **View All Found Items** — Displays all reported found items in a clean ASCII table.
5. **Search Items by Name** — Case-insensitive keyword search across item names and descriptions.
6. **Search Items by Category** — Filters items by standard campus category or keyword.
7. **Find Matching Lost and Found Items** — Runs `MatchingService` in a background thread (`Campus-Matching-Thread`) comparing category, item name, and description/location keywords to rank potential matches by confidence score.
8. **Update Item Status** — Updates item status (`LOST`, `FOUND`, `MATCHED`, `CLAIMED`, `RETURNED`, `CLOSED`) and persists changes immediately.
9. **View Item Details by ID** — Fetches a record by ID and renders its full details using runtime polymorphism (`LostItem` vs `FoundItem`).
10. **Display Statistics** — Computes total counts, pending vs resolved counts, resolution rate (`%`), and category breakdown.
11. **Exit** — Saves all records safely to `data/lost_found_records.dat` and exits cleanly.

---

## Package Structure

```text
smart/
├── src/
│   └── campus/
│       └── lostfound/
│           ├── main/
│           │   └── CampusLostFoundApp.java
│           ├── model/
│           │   ├── Item.java
│           │   ├── LostItem.java
│           │   └── FoundItem.java
│           ├── interfaces/
│           │   └── Searchable.java
│           ├── service/
│           │   ├── LostFoundService.java
│           │   └── MatchingService.java
│           ├── exception/
│           │   ├── InvalidInputException.java
│           │   └── ItemNotFoundException.java
│           └── util/
│               └── InputValidator.java
├── docs/
│   ├── flowchart.png
│   ├── FLOWCHART.md
│   ├── SAMPLE_INPUT_OUTPUT.md
│   ├── TEST_CASES_AND_RESULTS.md
│   └── Smart_Campus_Lost_and_Found_Report.pdf
├── bin/                      (generated after compilation)
├── data/                     (auto-created at runtime for lost_found_records.dat)
└── README.md
```

---

## Java Concepts Demonstrated

- **Classes & Objects**: Domain models, services, validator, and application runner.
- **Encapsulation**: `private` fields with `public` getters/setters across `Item`, `LostItem`, `FoundItem`, and `MatchResult`.
- **Inheritance & Method Overriding**: `LostItem` and `FoundItem` extend `Item` and override `getItemType()` and `displayDetails()`.
- **Abstract Classes**: `Item` defines abstract contracts (`getItemType()`, `displayDetails()`) and shared helper `printCommonDetails()`.
- **Interfaces**: `Searchable` defines search contracts implemented by `LostFoundService`.
- **Runtime Polymorphism**: `ArrayList<Item>` holds both `LostItem` and `FoundItem`; `Searchable` reference invokes `LostFoundService`; `item.displayDetails()` dispatches dynamically at runtime.
- **Packages**: Organized across `main`, `model`, `interfaces`, `service`, `exception`, and `util`.
- **Exception Handling & Custom Exceptions**: `InvalidInputException` and `ItemNotFoundException`, plus handling `NumberFormatException`, `IOException`, `ClassNotFoundException`, and `InterruptedException`.
- **Multithreading**: `MatchingService implements Runnable` runs in a dedicated `Thread` (`Campus-Matching-Thread`) synchronized via `join()`.
- **Wrapper Classes**: `Integer` (menu choice parsing, category/statistics counts) and `Double` (resolution percentage and match confidence score).
- **Collections Framework & ArrayList**: `ArrayList<Item>`, `ArrayList<MatchResult>`, `LinkedHashMap<String, Integer>`, and `HashSet<String>`.
- **File Persistence**: Java Object Serialization (`ObjectOutputStream` / `ObjectInputStream`) storing records to `data/lost_found_records.dat`.

---

## Prerequisites

- **JDK**: Java 8 or above (`javac` and `java` available on `PATH`). Verified on JDK 21.0.6 with `--release 8` compatibility.
- **IDE**: Antigravity IDE (or any Java-compatible terminal).

---

## How to Compile & Run from Antigravity Terminal

Open the integrated terminal inside Antigravity IDE at the project root (`c:\Users\PC\Desktop\smart`).

### PowerShell (Windows)

```powershell
# 1. Create output directory and compile all Java source files
New-Item -ItemType Directory -Force -Path bin | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d bin $files

# 2. Run the application
java -cp bin campus.lostfound.main.CampusLostFoundApp
```

### Command Prompt (CMD) or Bash

```bash
mkdir -p bin
javac -d bin src/campus/lostfound/exception/*.java src/campus/lostfound/interfaces/*.java src/campus/lostfound/model/*.java src/campus/lostfound/util/*.java src/campus/lostfound/service/*.java src/campus/lostfound/main/*.java
java -cp bin campus.lostfound.main.CampusLostFoundApp
```

---

## Documentation & Report

- Project Flowchart: [flowchart.png](docs/flowchart.png) and [FLOWCHART.md](docs/FLOWCHART.md)
- Sample Input & Output: [SAMPLE_INPUT_OUTPUT.md](docs/SAMPLE_INPUT_OUTPUT.md)
- Test Cases & Results: [TEST_CASES_AND_RESULTS.md](docs/TEST_CASES_AND_RESULTS.md)
- Complete Micro-Project Report (PDF): [Smart_Campus_Lost_and_Found_Report.pdf](docs/Smart_Campus_Lost_and_Found_Report.pdf)
