<?php
// Parent class has common student details.
class Student {
    private $name, $age, $department;
    function __construct($n, $a, $d) {
        $this->name=$n; $this->age=$a; $this->department=$d;
    }
    function getName() { return $this->name; }
    function getAge() { return $this->age; }
    function getDepartment() { return $this->department; }
}
// Child inherits getters and calls parent constructor.
class GraduateStudent extends Student {
    private $thesisTitle;
    function __construct($n, $a, $d, $t) {
        parent::__construct($n, $a, $d);
        $this->thesisTitle=$t;
    }
    function getThesisTitle() { return $this->thesisTitle; }
}
$s = new GraduateStudent('Priya', 24, 'BCA', 'AI in Healthcare Diagnostics');
echo 'Graduate Student: '.$s->getName().', '.$s->getAge().', '.$s->getDepartment().'<br>';
echo 'Thesis: '.$s->getThesisTitle();
