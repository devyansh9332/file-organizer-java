# 📁 File Organizer — Java

A lightweight Java-based utility that automatically organizes files in the Downloads folder into categorized directories based on their file extensions.

## Overview

The Downloads folder can quickly become cluttered with images, videos, documents, source code, music, archives, and other files.

**File Organizer — Java** automates this process by identifying each file and moving it into the appropriate category folder.

### Before

```text
Downloads/
├── photo.jpg
├── lecture.mp4
├── resume.pdf
├── program.java
├── song.mp3
├── project.zip
└── notes.docx
````

### After

```text
Downloads/
├── Images/
│   └── photo.jpg
├── Videos/
│   └── lecture.mp4
├── Documents/
│   ├── resume.pdf
│   └── notes.docx
├── Code/
│   └── program.java
├── Music/
│   └── song.mp3
└── Archives/
    └── project.zip
```

If a category folder already exists, the program automatically reuses it. If it does not exist, the program creates it automatically.

## ✨ Features

* Automatically organizes files from the Downloads folder
* Detects file categories using file extensions
* Creates category folders automatically
* Reuses existing category folders
* Prevents accidental file overwriting
* Generates unique filenames when duplicate filenames exist
* Moves unsupported file types into an `Others` folder
* Uses Java standard libraries
* No external dependencies required
* Lightweight command-line utility
* Works across Linux, Windows, and macOS with Java installed

## 📂 Supported Categories

| Category          | Supported File Types                                                                            |
| ----------------- | ----------------------------------------------------------------------------------------------- |
| **Images**        | JPG, JPEG, PNG, GIF, BMP, WEBP, SVG, ICO, TIFF, TIF                                             |
| **Videos**        | MP4, MKV, AVI, MOV, WMV, FLV, WEBM, M4V                                                         |
| **Documents**     | PDF, DOC, DOCX, TXT, ODT, RTF, TEX                                                              |
| **Data**          | CSV, XLS, XLSX, ODS, JSON, XML                                                                  |
| **Presentations** | PPT, PPTX, ODP                                                                                  |
| **Code**          | PY, C, CPP, H, HPP, JAVA, JS, TS, HTML, CSS, PHP, SQL, SH, BASH, RS, GO, RB, SWIFT, KT, KTS, CS |
| **Music**         | MP3, WAV, FLAC, AAC, OGG, M4A, OPUS                                                             |
| **Archives**      | ZIP, RAR, 7Z, TAR, GZ, BZ2, XZ                                                                  |
| **Applications**  | DEB, RPM, AppImage, EXE, MSI                                                                    |
| **Others**        | Unsupported or unknown file types                                                               |

## ⚙️ How It Works

The program follows a simple workflow:

```text
Start
  │
  ▼
Locate Downloads Folder
  │
  ▼
Scan Files
  │
  ▼
Read File Extension
  │
  ▼
Identify Category
  │
  ├── Image ─────────► Images/
  ├── Video ─────────► Videos/
  ├── Document ──────► Documents/
  ├── Data ──────────► Data/
  ├── Presentation ──► Presentations/
  ├── Code ──────────► Code/
  ├── Music ─────────► Music/
  ├── Archive ───────► Archives/
  ├── Application ───► Applications/
  └── Unknown ───────► Others/
  │
  ▼
Create Folder If Required
  │
  ▼
Generate Safe Destination
  │
  ▼
Move File
  │
  ▼
Next File
```

## 🚀 Requirements

* Java JDK 8 or later
* Git
* No external libraries or dependencies

## 🐧 Linux Installation

### Ubuntu / Debian

Install Java and Git:

```bash
sudo apt update
sudo apt install default-jdk git -y
```

Verify:

```bash
java --version
javac --version
git --version
```

### Fedora

```bash
sudo dnf install java-latest-openjdk git -y
```

Verify:

```bash
java --version
javac --version
git --version
```

## 🍎 macOS Installation

Install Java and Git using Homebrew:

```bash
brew install openjdk git
```

Verify:

```bash
java --version
javac --version
git --version
```

## 🪟 Windows Installation

Install a Java JDK such as OpenJDK or Eclipse Temurin.

After installation, open PowerShell or Command Prompt and verify:

```powershell
java --version
javac --version
git --version
```

## 📥 Clone the Repository

Using SSH:

```bash
git clone git@github.com:devyansh9332/file-organizer-java.git
```

Or using HTTPS:

```bash
git clone https://github.com/devyansh9332/file-organizer-java.git
```

Navigate into the project:

```bash
cd file-organizer-java
```

## 🔨 Compilation

Compile the program using:

```bash
javac FileOrganizer.java
```

If the compilation completes without errors, a `FileOrganizer.class` file will be generated.

## ▶️ Usage

Run the program:

```bash
java FileOrganizer
```

The program automatically detects the current user's Downloads directory and organizes files into their corresponding category folders.

## 🖥️ Example Output

```text
=============================================
        DOWNLOADS FILE ORGANIZER
=============================================

Organizing: /home/user/Downloads

[Images] wallpaper.jpg
[Videos] lecture.mp4
[Documents] resume.pdf
[Code] program.java
[Code] program.py
[Music] song.mp3
[Archives] project.zip

=============================================
        DOWNLOADS FILE ORGANIZER
=============================================
Files moved:   7
Files skipped: 0
Organization complete!
=============================================
```

## 🔒 File Safety

The program does not overwrite existing files.

If a file with the same name already exists, a unique filename is generated automatically.

For example:

```text
photo.jpg
photo_1.jpg
photo_2.jpg
photo_3.jpg
```

This prevents existing files from being accidentally replaced.

## 📁 Project Structure

```text
file-organizer-java/
├── FileOrganizer.java
├── README.md
└── .gitignore
```

Compiled `.class` files are excluded from version control using `.gitignore`.

## 🛠️ Technologies

* Java
* Java NIO
* Java Collections Framework
* `java.nio.file`
* `java.util`
* Git

## 🧠 Concepts Demonstrated

* Classes
* Methods
* Static fields
* HashMap
* Arrays
* Strings
* Loops
* Conditional statements
* Exception handling
* File handling
* Directory handling
* Path management
* File extension detection
* File-system operations
* Automatic directory creation
* Duplicate filename handling
* Command-line utilities
* File automation

## 🔄 Example Workflow

Suppose the Downloads folder contains:

```text
Downloads/
├── image1.jpg
├── image2.png
├── video.mp4
├── resume.pdf
├── notes.txt
├── calculator.java
├── program.py
├── song.mp3
└── backup.zip
```

After running the program:

```text
Downloads/
├── Images/
│   ├── image1.jpg
│   └── image2.png
├── Videos/
│   └── video.mp4
├── Documents/
│   ├── resume.pdf
│   └── notes.txt
├── Code/
│   ├── calculator.java
│   └── program.py
├── Music/
│   └── song.mp3
└── Archives/
    └── backup.zip
```

## 🔮 Future Improvements

* Custom directory selection
* Command-line arguments
* GUI interface
* Dry-run mode
* Activity logging
* Undo functionality
* Custom categories
* Configurable file extensions
* Scheduled automatic organization
* Configuration file support
* File organization statistics
* Improved error handling
* Recursive directory organization

## 👨‍💻 Author

**SudoTerminal**

## License

This project is open source and available for personal and educational use.

```
```
