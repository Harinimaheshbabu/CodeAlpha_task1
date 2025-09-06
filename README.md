# Student Grade Tracker (Java)

##  Project Overview
This is a Java console-based program to manage student grades. 
It allows users to:
- Enter student names and grades
- Generate a summary report with remarks
- Calculate statistics (average, highest, lowest scores)
- Save the report to a text file for future reference

## Technologies Used
- Java (Core)
- File I/O
- ArrayList

## How to Run
1. Compile the program:
   javac StudentGradeTracker.java
2. Run the program:
   java StudentGradeTracker
3. Enter the number of students, their names, and grades.
4. View the summary report in the console and in `GradeReport.txt`.

## Sample Output
--- Student Grade Report ---
Name         Grade    Remark    
----------------------------------
Harini       98       Excellent 
Nithilan     96       Excellent 
Arjun        97       Excellent 
Hama         90       Excellent 

Class Statistics:
-----------------
Total Students : 4
Average Score  : 95.25
Highest Score  : 98
Lowest Score   : 90

##  Future Enhancements
- Search student by ID/name
- Sort students by grade
- GUI version using Java Swing
- Export report as CSV for Excel
