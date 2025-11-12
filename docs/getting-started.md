# Getting Started with Mars Mission Programming Academy

This guide will help you set up your development environment and start your first lesson in the Mars Mission Programming Academy.

## Table of Contents

1. [System Requirements](#system-requirements)
2. [Installing BlueJ](#installing-bluej)
3. [Getting the Course Materials](#getting-the-course-materials)
4. [Opening Your First Project](#opening-your-first-project)
5. [Understanding the BlueJ Interface](#understanding-the-bluej-interface)
6. [Compiling and Running Code](#compiling-and-running-code)
7. [Basic File Navigation](#basic-file-navigation)
8. [Next Steps](#next-steps)

---

## System Requirements

To complete the lessons in this academy, you'll need:

- **Operating System:** Windows 10/11, macOS 10.14+, or Linux
- **RAM:** At least 2 GB available
- **Disk Space:** 500 MB for BlueJ and course materials
- **Java:** JDK 11 or higher (BlueJ installer includes this)

---

## Installing BlueJ

BlueJ is a beginner-friendly Java development environment designed specifically for learning programming.

### Step 1: Download BlueJ

1. Visit the official BlueJ website: [www.bluej.org](https://www.bluej.org)
2. Click on the **Download** button
3. Select the version for your operating system:
   - **Windows:** Download the Windows installer (.msi file)
   - **macOS:** Download the macOS installer (.dmg file)
   - **Linux:** Download the appropriate package (.deb for Ubuntu/Debian, .rpm for Fedora/Red Hat)

**Recommended Version:** BlueJ 5.0 or higher

### Step 2: Install BlueJ

#### Windows Installation

1. Double-click the downloaded `.msi` file
2. Follow the installation wizard:
   - Accept the license agreement
   - Choose installation location (default is fine)
   - Select "Complete" installation
3. Click **Install** and wait for completion
4. Click **Finish**

The installer includes the Java Development Kit (JDK), so you don't need to install Java separately.

#### macOS Installation

1. Double-click the downloaded `.dmg` file
2. Drag the BlueJ icon into your Applications folder
3. Open your Applications folder and double-click BlueJ
4. If you see a security warning, go to **System Preferences** > **Security & Privacy** and click **Open Anyway**

If you don't have Java installed, macOS will prompt you to install it. Follow the on-screen instructions.

#### Linux Installation

**Ubuntu/Debian:**
```bash
sudo dpkg -i bluej-*.deb
sudo apt-get install -f  # Install dependencies if needed
```

**Fedora/Red Hat:**
```bash
sudo rpm -i bluej-*.rpm
```

**Alternative (All Linux Distributions):**
```bash
# Extract the generic Linux package
tar -xzf BlueJ-linux-*.tar.gz
cd bluej
./bluej  # Run BlueJ
```

### Step 3: Verify Installation

1. Launch BlueJ from your applications menu or desktop shortcut
2. You should see the BlueJ welcome screen with a menu bar at the top
3. Click **Help** > **About BlueJ** to verify the version number

If BlueJ opens successfully, you're ready to proceed!

---

## Getting the Course Materials

There are two ways to get the Mars Mission Programming Academy materials:

### Option 1: Clone with Git (Recommended)

If you have Git installed, this is the easiest way to get and update course materials.

1. **Install Git** (if not already installed):
   - **Windows:** Download from [git-scm.com](https://git-scm.com)
   - **macOS:** Install via Homebrew: `brew install git` or use Xcode Command Line Tools
   - **Linux:** `sudo apt-get install git` (Ubuntu/Debian) or `sudo yum install git` (Fedora/Red Hat)

2. **Open Terminal/Command Prompt**

3. **Navigate to your desired location**:
   ```bash
   cd ~/Documents  # macOS/Linux
   cd C:\Users\YourName\Documents  # Windows
   ```

4. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd Algorithmen
   ```

5. **Verify the files**:
   ```bash
   ls  # macOS/Linux
   dir  # Windows
   ```
   You should see folders: `lessons`, `solutions`, `docs`, `assets`, `agent-os`

### Option 2: Download ZIP

If you don't want to use Git:

1. Go to the repository on GitHub
2. Click the green **Code** button
3. Select **Download ZIP**
4. Extract the ZIP file to a location you'll remember (e.g., `Documents/Algorithmen`)
5. Note the full path to this folder - you'll need it to open projects in BlueJ

**Example Paths:**
- **Windows:** `C:\Users\YourName\Documents\Algorithmen`
- **macOS:** `/Users/YourName/Documents/Algorithmen`
- **Linux:** `/home/YourName/Documents/Algorithmen`

---

## Opening Your First Project

Now that you have BlueJ and the course materials, let's open your first lesson!

### Step-by-Step Instructions

1. **Launch BlueJ**

2. **Open a Project**:
   - Click **Project** in the menu bar
   - Select **Open Project...**

3. **Navigate to Lesson 1**:
   - Browse to where you saved the course materials
   - Open the `Algorithmen` folder
   - Open the `lessons` folder
   - Open the `lesson-01-variables-and-sensor-data` folder
   - Click **Open** (or **Choose** on macOS)

   **Full Path Example:**
   - Windows: `C:\Users\YourName\Documents\Algorithmen\lessons\lesson-01-variables-and-sensor-data`
   - macOS/Linux: `/Users/YourName/Documents/Algorithmen/lessons/lesson-01-variables-and-sensor-data`

4. **Wait for BlueJ to load the project**:
   - You should see class boxes appear in the main window
   - The window title should show "lesson-01-variables-and-sensor-data"

If you see the class diagram with boxes representing your Java classes, congratulations - you've successfully opened your first project!

---

## Understanding the BlueJ Interface

BlueJ has a simple, visual interface designed for learning. Here's what you'll see:

### Main Window Components

```
┌─────────────────────────────────────────────────────┐
│ File  Edit  Tools  View  Project  Help             │  ← Menu Bar
├─────────────────────────────────────────────────────┤
│ [Compile] [+] [-]                                   │  ← Toolbar
├─────────────────────────────────────────────────────┤
│                                                     │
│   ┌──────────────────┐                             │
│   │ MarsRoverSensors │  ← Class Diagram            │
│   └──────────────────┘                             │  ← Main Canvas
│                                                     │
│                                                     │
├─────────────────────────────────────────────────────┤
│ Terminal Window                                     │  ← Output Area
│ >                                                   │
└─────────────────────────────────────────────────────┘
```

### Key Interface Elements

**1. Class Diagram (Main Canvas)**
- Shows visual boxes representing each Java class
- Colored stripes indicate compilation status:
  - **Diagonal stripes:** Not compiled or code changed since last compilation
  - **Solid color:** Compiled and up-to-date
- Double-click a class box to view/edit its code

**2. Toolbar**
- **Compile:** Compiles all classes in the project
- **+/- buttons:** Zoom in/out on the class diagram

**3. Terminal Window**
- Shows output from your programs (when you use `System.out.println()`)
- Also displays compilation errors
- Can be toggled on/off via **View** > **Show Terminal**

**4. Object Bench** (bottom of main window, when visible)
- Shows created objects (not used in Lesson 1)
- Useful in later lessons when working with objects

---

## Compiling and Running Code

### Step 1: View the Code

1. **Double-click** the `MarsRoverSensors` class box in the class diagram
2. The code editor window will open showing the Java code
3. Read through the code and comments

### Step 2: Compile the Code

**Method 1: Compile Individual Class**
- Click the **Compile** button in the code editor window

**Method 2: Compile All Classes**
- Click the **Compile** button in the main toolbar (compiles entire project)

**Method 3: Keyboard Shortcut**
- Press **Ctrl+K** (Windows/Linux) or **Cmd+K** (macOS)

**What to look for:**
- **Success:** The class box changes from striped to solid color
- **Error:** The compiler shows error messages in the bottom panel

**Important:** Always compile your code after making changes, before running it!

### Step 3: Run the Code

1. **Right-click** on the `MarsRoverSensors` class box in the class diagram
2. Select **void main(String[] args)** from the context menu
3. A dialog may appear - just click **OK** (we're not passing any arguments)
4. Check the **Terminal Window** at the bottom to see the output

**Expected Output for MarsRoverSensors:**
```
[SOL 42] SENSOR REPORT: Temperature -45.3 C | Pressure 650.0 Pa | CO₂ 95.2% | Status: OPERATIONAL
Daily Average Temperature: -45.3 C
```

### Step 4: Modify and Re-run

Try making a small change:
1. Double-click `MarsRoverSensors` to open the code editor
2. Find the line: `int missionDay = 42;`
3. Change `42` to `100`
4. Click **Compile** (or press Ctrl+K)
5. Right-click the class and run `void main(String[] args)` again
6. Notice how the output changes to `[SOL 100]`

Congratulations! You've just modified and run your first Java program!

---

## Basic File Navigation

### Lesson Directory Structure

```
lesson-01-variables-and-sensor-data/
├── MarsRoverSensors.java       ← Main reference code
├── lesson01.md                 ← Lesson documentation
├── README.md                   ← Quick start guide
├── package.bluej               ← BlueJ project file
└── exercises/                  ← Practice exercises
    ├── Exercise01.java
    ├── Exercise02.java
    ├── Exercise03.java
    └── Exercise04_Extension.java
```

### Opening Exercise Files

Exercises are located in a subfolder. To work on them:

**Option 1: Open Exercise Project in BlueJ**
1. Close the current project (**Project** > **Close**)
2. Open the exercises folder as a new project:
   - **Project** > **Open Project...**
   - Navigate to `lessons/lesson-01-variables-and-sensor-data/exercises/`
   - Click **Open**

**Option 2: View in External Editor**
1. Use your file manager to browse to the `exercises/` folder
2. Open exercise files in any text editor
3. Copy/paste completed code into BlueJ for testing

### Finding Solution Files

Solutions are stored separately to avoid spoilers:

```
Algorithmen/
└── solutions/
    └── lesson-01-variables-and-sensor-data/
        ├── MarsRoverSensors_Solution.java
        └── exercises/
            ├── Exercise01_Solution.java
            ├── Exercise02_Solution.java
            ├── Exercise03_Solution.java
            └── Exercise04_Extension_Solution.java
```

**Best Practice:** Only look at solutions AFTER you've attempted the exercise yourself!

### Reading Markdown Documentation

Markdown files (`.md`) contain lesson documentation and guides:

- **lesson01.md:** Complete lesson with explanations and examples
- **README.md:** Quick start guides for each lesson
- **This file:** getting-started.md

**How to Read Markdown Files:**

**Option 1: GitHub (if connected)**
- Markdown files automatically render nicely on GitHub
- Just click the file to view

**Option 2: Text Editor**
- Open with any text editor (Notepad, TextEdit, VS Code, etc.)
- You'll see the raw markdown syntax

**Option 3: Markdown Viewer**
- Use a dedicated markdown viewer/editor like:
  - **Typora** (cross-platform, free trial)
  - **MacDown** (macOS, free)
  - **MarkText** (cross-platform, free)
  - **VS Code** with markdown preview (free)

---

## Next Steps

You're all set up! Here's what to do next:

### 1. Read the Lesson Documentation

Open and read `lessons/lesson-01-variables-and-sensor-data/lesson01.md` to understand the concepts you'll be learning.

### 2. Study the Reference Code

Open `MarsRoverSensors.java` in BlueJ and read through the code carefully. The comments explain each concept.

### 3. Complete the Exercises

Work through the exercises in order:
1. **Exercise01.java** - Basic variable declaration
2. **Exercise02.java** - Simple calculations
3. **Exercise03.java** - Output formatting
4. **Exercise04_Extension.java** - Optional challenge

### 4. Check Your Understanding

Answer the reflection questions in the lesson documentation to test your conceptual understanding.

### 5. Move to Lesson 2

Once you've completed Lesson 1, you'll be ready for Lesson 2: Conditionals and Decision Making!

---

## Common Setup Issues

### BlueJ Won't Open
- **Windows:** Check if Java is installed: Open Command Prompt and type `java -version`
- **macOS:** Install Java if prompted by the system
- **Linux:** Install default JDK: `sudo apt-get install default-jdk`

### Can't Find Course Files
- Double-check the extraction location of the ZIP file
- Use your file manager's search feature to find "lesson-01-variables-and-sensor-data"
- Note the complete path and use it when opening in BlueJ

### Class Doesn't Appear in BlueJ
- Make sure you opened the correct folder (it should contain `.java` and `package.bluej` files)
- Try closing and reopening the project
- Check if there's a `.bluej` or `package.bluej` file in the folder

### Terminal Window Not Showing
- Go to **View** > **Show Terminal** in the BlueJ menu
- The terminal is where your program output appears

---

## Additional Resources

- **BlueJ Official Tutorial:** [www.bluej.org/tutorial/tutorial.html](https://www.bluej.org/tutorial/tutorial.html)
- **BlueJ Video Tutorials:** [www.bluej.org/tutorial/videos.html](https://www.bluej.org/tutorial/videos.html)
- **Troubleshooting Guide:** See `/docs/troubleshooting.md` for common errors and solutions
- **Java Basics:** [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/index.html)

---

## Need Help?

If you encounter issues not covered here:

1. Check the **[Troubleshooting Guide](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)** for common problems
2. Review the lesson-specific README in each lesson folder
3. Consult the BlueJ documentation at [www.bluej.org](https://www.bluej.org)

---

**Ready to start coding? Head to Lesson 1!**

[Go to Lesson 1 README](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)
