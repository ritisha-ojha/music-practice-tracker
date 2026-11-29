# Music Practice Tracker

A Java command-line application that allows musicians to log their practice sessions to a CSV file and view summary statistics to track their progress. 

## The Problem

Tracking how much time I spent practicing, what pieces I played, and how often I practiced on the violin and piano is tough to manage in google docs or handwritten notes and hard to analyze overtime. I care about this because consistent practice and small progress is key to mastering any musical instrument and it can be hard to track my habits and practice stats without a structured method. 

## How It Works

The Music Practice Tracker is a terminal-based Java application. When started, it loads the past practice records from the sessions.csv file (located in the root project folder)using BufferedReader and stores them in an ArrayList in memory for active use during runtime. Next, it prints a display menu with 3 choices . . . the user can either log a practice session, view the summary, or exit the program. Using java.util.Scanner, it grabs the user's choice. When users log a practice session they specify their instrument and practice time in minutes (this input is again saved into a variable using the java.util.Scanner, added to the ArrayList, and used to calculate summary statistics). Finally, new practice entries are saved back to the sessions.csv file in the root folder using PrintWriter. 

![System diagram](./docs/System%20Diagram.png)

## Tech Stack

- **Language:** Java
- **Packages & Classes:** java.io (BufferedReader, PrintWriter), java.util.ArrayList, java.util.Scanner
- **External tools:** None

## MVP Scope
The Minimum Viable Product (MVP) for this version includes:
- Interactive command-line menu loop using 'java.util.Scanner'.
- Practice session logging (capturing instrument and practice time in minutes).
- In-memory data management using 'java.util.ArrayList'.
- Summary statistic calculations displaying total practice time and session counts.
- File I/O persistence reading from and writing to 'sessions.csv' in the root folder. 

## Setup

Step-by-step: how does someone who just cloned your repo get it
running?

```bash
git clone https://github.com/ritisha-ojha/music-practice-tracker
cd music-practice-tracker
javac src/Main.java
java -cp src Main
```

## Usage

How to actually run the thing, with examples.

```bash
javac src/Main.java
java -cp src Main
```

*Sample Terminal Interaction:*
```text
Welcome to the Music Practice Tracker!
Display Main Menu:
1. Log Practice
2. View Summary
3. View Summary by Instrument
4. Exit
Enter your choice: 1
Enter instrument: Violin
Enter practice time (minutes): 30
Session saved successfully to the file!
Display Main Menu:
1. Log Practice
2. View Summary
3. View Summary by Instrument
4. Exit
Enter your choice: 4
Thank you for choosing the Music Practice Tracker!
```

## Roadmap

Features you haven't built yet but plan to.

- [ ] Add focus rating and specific piece titles as features.
- [x] Let the user look at the list of logs for a specific instrument (ex: violin vs piano)

## Demo

Watch the video walkthrough of the project here: [Music Practice Tracker Demo](https://drive.google.com/file/d/1yG8B8KEalsLxd16R8hptWxtDiaDI1fZe/view?usp=sharing)

## Author

Ritisha Ojha, [GitHub Profile](https://github.com/ritisha-ojha)
