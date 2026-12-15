<?php
// Student class stores private data; getters read it.
class Student {
    private $name, $age, $department;
    function __construct($name, $age, $department) {
        $this->name = $name;
        $this->age = $age;
        $this->department = $department;
    }
    function getName() { return $this->name; }
    function getAge() { return $this->age; }
    function getDepartment() { return $this->department; }
}
// Create two objects.
$a = new Student('Ankita', 20, 'BCA');
$b = new Student('Rohit', 21, 'BCA');
echo 'Student 1: ' . $a->getName() . ', ' . $a->getAge() . ', ' . $a->getDepartment() . '<br>';
echo 'Student 2: ' . $b->getName() . ', ' . $b->getAge() . ', ' . $b->getDepartment();
