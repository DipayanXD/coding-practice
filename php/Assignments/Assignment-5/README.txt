PHP Lab Assignment 5 - Easy Version
BCAC501 | Object-Oriented Programming | 11 Tasks

HOW TO RUN
1. Extract this folder into C:\xampp\htdocs\Assignment-5\ (or your existing PHP project folder).
2. Start Apache in XAMPP.
3. Visit http://localhost/Assignment-5/Q1.php (change filename for Q2.php to Q11.php).
4. No MySQL database is required for Assignment 5.
5. Each Q file is independent. Do not include two different Q files in one PHP script because they reuse class names.
6. Copy each code and its actual output by hand for your lab notebook.

EXPECTED OUTPUTS
Q1: Student 1: Ankita, 20, BCA | Student 2: Rohit, 21, BCA
Q2: Graduate Student: Priya, 24, BCA | Thesis: AI in Healthcare Diagnostics
Q3: Student describe(): Ankita is a BCA student. | GraduateStudent describe(): Priya is a BCA student. Currently working on thesis: AI in Healthcare Diagnostics.
Q4: Circle area: 78.54 | Rectangle area: 24 | Cannot instantiate abstract class Shape
Q5: Salary of Rs.50000 paid to employee. | Invoice of Rs.12000 settled with vendor.
Q6: Total students created: 3
Q7: Course: BCAC501 - PHP with MySQL | Enrolled Students: | 1. Ankita | 2. Rohit
Q8: Ankita (20, BCA)
Q9: Via class name: Techno Main Salt Lake | Via object: Techno Main Salt Lake
Q10: Student log: [CURRENT DATE/TIME] Action: Registered | Course log: [CURRENT DATE/TIME] Action: New enrollment
Q11: Attempting to create Student with age -5... | Caught InvalidAgeException: Age must be between 0 and 100.

NOTE: Q4 catches the error instead of crashing the browser, while proving that new Shape() is forbidden.
These examples use PHP 8+ syntax (constructor property promotion in Q4, Q7 and Q8).
