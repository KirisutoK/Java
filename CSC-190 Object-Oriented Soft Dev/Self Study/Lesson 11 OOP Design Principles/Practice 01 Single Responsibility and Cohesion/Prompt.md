# Lesson 11: Practice 1: 'Single Responsibility and Cohesion'

---

## Quick Introduction

**Single Responsibility Principle (SRP)**
- A class should have only **one reason to change**
- If a class stores data, calculates values, prints output, AND saves files, then a change to any one of those jobs forces you to edit the same class

**Cohesion**
- How closely related everything inside a class is
- **High cohesion:** every field and method serves the same purpose
- **Low cohesion:** the class is a dumping ground of unrelated jobs

---

## The Situation

The `Student` class below works, but it does **four unrelated jobs**: it stores data, does calculations, prints a report, and saves to a file.

```java
import java.io.FileWriter;
import java.io.IOException;

public class Student {
    private String name;
    private double[] grades;

    public Student(String name, double[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double getAverage() {
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }

    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }

    public void printReport() {
        System.out.println("Student: " + name);
        System.out.println("Average: " + getAverage());
        System.out.println("Grade: " + getLetterGrade());
    }

    public void saveToFile(String path) throws IOException {
        try (FileWriter fw = new FileWriter(path)) {
            fw.write(name + "," + getAverage() + "," + getLetterGrade());
        }
    }
}
```

---

## Your Task

Refactor this into **separate classes**, where each class has exactly one job.

**Jobs to separate:**
- **Data:** a class that only holds the student's information (name and grades) and gives access to it
- **Calculation:** a class that only calculates the average and the letter grade
- **Display:** a class that only prints the report
- **Storage:** a class that only saves the student to a file

**Rules:**
- The class names and structure are your call
- Keep the same behavior as the original
- Above each class, add a one-line comment stating its single responsibility
    - Example: `// Responsibility: calculates grade values only`

---

## In Your `main`

- Create a student named `"Alex"` with grades `{92, 85, 78, 96}`
- **Print** the report using your display class
- Save the student to a file using your storage class
- **Print** a message confirming the file was saved

**Expected output** (your save message wording can differ):
```
Student: Alex
Average: 87.75
Grade: B
Saved successfully!
```

---

## Pass Criteria

- The code compiles and runs with the output above
- No class does more than one of the four jobs
- Each class has its responsibility comment

---

## My Notes

*(Write anything you want to remember about this practice here)*