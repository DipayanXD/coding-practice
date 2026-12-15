<?php
// Static count is shared by all Student objects.
class Student {
    private $name, $age, $department;
    private static $totalStudents = 0;
    function __construct($n, $a, $d) {
        $this->name=$n; $this->age=$a; $this->department=$d;
        self::$totalStudents++;
    }
    static function getTotalStudents() { return self::$totalStudents; }
}
new Student('Ankita', 20, 'BCA');
new Student('Rohit', 21, 'BCA');
new Student('Priya', 24, 'BCA');
echo 'Total students created: '.Student::getTotalStudents();
