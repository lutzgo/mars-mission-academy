# Mars Mission Programming Academy

**Learn to code by exploring the Red Planet!**

Welcome to the Mars Mission Programming Academy, a hands-on programming curriculum designed to teach high school students the fundamentals of computer science through the exciting context of Mars exploration.

## About This Project

The Mars Mission Programming Academy transforms abstract programming concepts into concrete, meaningful challenges. As a student engineer in this academy, you'll write code that processes real Mars rover sensor data, makes critical mission decisions, and keeps the crew safe on humanity's first interplanetary expedition.

Each lesson builds your skills progressively while maintaining an engaging narrative that connects programming to real-world scientific applications.

## Target Audience

This curriculum is designed for:
- **High school students** (ages 14-18)
- **First-time programmers** with no prior coding experience
- **Self-guided learners** who want hands-on challenges
- **STEM enthusiasts** interested in space exploration and computer science

## Technology Stack

- **Programming Language:** Java 11+
- **Development Environment:** BlueJ IDE 5.x+
- **Version Control:** Git
- **Documentation:** Markdown

## Getting Started

### Prerequisites

Before starting the lessons, you'll need:
1. **BlueJ IDE** installed on your computer (version 5.x or higher)
2. **Java Development Kit (JDK)** version 11 or higher
3. **Git** for cloning the repository (optional - you can also download as a ZIP)
4. A **text editor** for viewing markdown files (or read them on GitHub)

### Setup Instructions

#### Option 1: Clone with Git (Recommended)
```bash
git clone <repository-url>
cd Algorithmen
```

#### Option 2: Download ZIP
1. Click the green "Code" button on GitHub
2. Select "Download ZIP"
3. Extract the ZIP file to a location on your computer
4. Note the folder path for opening in BlueJ

### Opening a Lesson in BlueJ

1. Launch BlueJ
2. Click **Project** > **Open Project...**
3. Navigate to the lesson folder (e.g., `lessons/lesson-01-variables-and-sensor-data/`)
4. Click **Open**
5. The lesson files will appear in BlueJ's class diagram

For detailed setup instructions, see **[Getting Started Guide](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)**.

## Curriculum Overview

### Lesson 1: Variables and Sensor Data
**Status:** Available
**Difficulty:** Beginner
**Estimated Time:** 1-2 hours

Learn the fundamentals of variables and data types by processing Mars rover sensor readings. Store temperature, atmospheric pressure, and CO₂ data using appropriate data types, then perform calculations and create formatted sensor reports.

**What You'll Learn:**
- Variable declaration and initialization
- Basic data types (`int`, `double`, `String`, `boolean`)
- Simple arithmetic operations
- String concatenation and output formatting
- Data precision in scientific computing

**Start Here:** [Lesson 1 README](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)

### Lesson 2: Conditionals and Decision Making
**Status:** Coming Soon
**Difficulty:** Beginner-Intermediate

Make your Mars rover programs respond intelligently to sensor data using conditional statements.

### Lesson 3: Loops and Repetition
**Status:** Planned
**Difficulty:** Intermediate

Process multiple sensor readings over time using loops and iteration.

### Future Lessons
Additional lessons covering methods, arrays, object-oriented programming, and more advanced topics are in development.

## Repository Structure

```
Algorithmen/
├── lessons/                          # Lesson materials for students
│   └── lesson-01-variables-and-sensor-data/
│       ├── README.md                 # Lesson quick start guide
│       ├── lesson01.md               # Complete lesson documentation
│       ├── MarsRoverSensors.java     # Reference implementation
│       ├── package.bluej             # BlueJ project file
│       └── exercises/                # Practice exercises
│           ├── Exercise01.java
│           ├── Exercise02.java
│           ├── Exercise03.java
│           └── Exercise04_Extension.java
│
├── solutions/                        # Solution files (for self-checking)
│   └── lesson-01-variables-and-sensor-data/
│       ├── MarsRoverSensors_Solution.java
│       └── exercises/
│
├── docs/                            # Supporting documentation
│   ├── getting-started.md           # Setup and installation guide
│   └── troubleshooting.md           # Common issues and solutions
│
├── assets/                          # Course materials and resources
│   └── Algorithmen.pdf              # Reference textbook
│
└── agent-os/                        # Development specifications
    └── specs/                       # Technical specifications for lessons
```

## Learning Philosophy

The Mars Mission Programming Academy is built on these core principles:

### 1. Context-Driven Learning
Every programming concept is introduced through a meaningful real-world scenario. Instead of learning variables in isolation, you'll use them to solve actual problems that Mars mission engineers face.

### 2. Progressive Difficulty
Lessons build carefully on each other, introducing one new concept at a time. Early exercises provide heavy scaffolding, while later challenges encourage independent problem-solving.

### 3. Hands-On Practice
Reading about code isn't enough - you learn by doing. Each lesson includes multiple exercises that let you practice concepts immediately.

### 4. Self-Guided Exploration
All materials are designed for independent study. Clear documentation, example code, and solution files enable you to learn at your own pace.

### 5. Scientific Authenticity
Sensor values, calculations, and scenarios are based on real Mars mission data. You'll develop an appreciation for how programming supports actual scientific research.

## How to Use This Curriculum

### For Students

1. **Start with Lesson 1** - even if you have some programming experience, the Mars Mission context will make it engaging
2. **Read the lesson documentation** before diving into code
3. **Study the reference implementation** to see concepts in action
4. **Complete exercises in order** - they're designed to build progressively
5. **Try the extension challenges** if you want to push yourself further
6. **Check solutions only after attempting exercises** - struggle is part of learning!
7. **Answer reflection questions** to test your conceptual understanding

### For Educators

This curriculum can be used:
- As a complete introductory programming course
- As supplementary material for existing computer science classes
- For coding clubs or after-school programs
- For individual tutoring or homeschool education

All materials are self-contained and documented for independent student use, but can also be adapted for classroom instruction.

## Additional Resources

- **Getting Started Guide:** [docs/getting-started.md](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
- **Troubleshooting Guide:** [docs/troubleshooting.md](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)
- **Algorithmen.pdf:** Reference textbook included in `assets/` folder
- **BlueJ Documentation:** [www.bluej.org/doc/documentation.html](https://www.bluej.org/doc/documentation.html)
- **Java Tutorials:** [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)

## Support and Feedback

Encountering issues? Have suggestions for improvements?

1. Check the **[Troubleshooting Guide](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)** for common issues
2. Review the **[Getting Started Guide](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)** for setup help
3. Check lesson-specific README files for lesson-related questions

## Project Status

**Current Version:** 1.0 (Lesson 1 Released)
**Last Updated:** October 2025

### Completed
- Lesson 1: Variables and Sensor Data

### In Development
- Lesson 2: Conditionals and Decision Making
- Lesson 3: Loops and Repetition

### Planned
- Additional lessons covering methods, arrays, object-oriented programming, and advanced topics

## License

This educational project is designed to make programming accessible and engaging for high school students worldwide.

---

## Quick Links

- [Start with Lesson 1](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)
- [Getting Started Guide](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
- [Troubleshooting](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)

**Ready to begin your Mars mission? Start with Lesson 1!**

---

*Mars Mission Programming Academy - Teaching the next generation of programmers through space exploration*
