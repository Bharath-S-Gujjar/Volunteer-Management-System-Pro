# Volunteer Management System Pro

A Java Swing desktop application for **NayePankh Foundation** to manage volunteers.

## Requirements

- Java JDK 8 or higher
- No external libraries, Maven, Gradle, or database needed

## How to Run

```bash
cd VolunteerManagementSystemPro
javac *.java
java Main
```

## Login Credentials

| Field    | Value     |
|----------|-----------|
| Username | `admin`   |
| Password | `admin123`|

## Features

- Add, view, search, and delete volunteers
- Auto-generated volunteer IDs (NP001, NP002, …)
- Generate reports by interest category
- Data saved to `volunteers.dat` using Java Serialization

## Project Files

| File | Description |
|------|-------------|
| `Main.java` | Application entry point |
| `LoginFrame.java` | Login screen |
| `DashboardFrame.java` | Main dashboard |
| `Volunteer.java` | Volunteer model |
| `VolunteerForm.java` | Add volunteer form |
| `VolunteerTable.java` | JTable helper |
| `VolunteerManager.java` | Business logic |
| `FileHandler.java` | File persistence |
| `ReportGenerator.java` | Report generation |
