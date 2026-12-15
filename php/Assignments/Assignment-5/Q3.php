<?php
// Parent provides basic description.
class Student {
    protected $name, $department;
    function __construct($n, $d) { $this->name=$n; $this->department=$d; }
    function describe() { return "$this->name is a $this->department student."; }
}
// Child overrides describe(), reusing parent output.
class GraduateStudent extends Student {
    private $thesisTitle;
    function __construct($n, $d, $t) {
        parent::__construct($n, $d);
        $this->thesisTitle=$t;
    }
    function describe() {
        return parent::describe().' Currently working on thesis: '.$this->thesisTitle.'.';
    }
}
$a = new Student('Ankita', 'BCA');
$b = new GraduateStudent('Priya', 'BCA', 'AI in Healthcare Diagnostics');
echo 'Student describe(): '.$a->describe().'<br>';
echo 'GraduateStudent describe(): '.$b->describe();
