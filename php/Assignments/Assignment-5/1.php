<?php
class Student {
    public $name = "Enakshi";

    public function display() {
        echo "Welcome, " . $this->name;
    }
}

$obj = new Student();
$obj->display();
?>

