<?php
class Student {
    function __construct(private $name) {}
    function getName() { return $this->name; }
}
// Course HAS an array of Student objects (composition).
class Course {
    private $students = [];
    function enrollStudent(Student $student) { $this->students[]=$student; }
    function listStudents() {
        foreach ($this->students as $i => $s)
            echo ($i+1).'. '.$s->getName().'<br>';
    }
}
$c = new Course();
$c->enrollStudent(new Student('Ankita'));
$c->enrollStudent(new Student('Rohit'));
echo 'Course: BCAC501 - PHP with MySQL<br>Enrolled Students:<br>';
$c->listStudents();
