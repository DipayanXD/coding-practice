<?php
class Student {
    function __construct(private $name, private $age, private $department) {}
    // PHP automatically calls __toString() on echo $object.
    function __toString() { return "$this->name ($this->age, $this->department)"; }
}
$student = new Student('Ankita', 20, 'BCA');
echo $student;
