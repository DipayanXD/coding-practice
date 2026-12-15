<?php
// Custom exception extends built-in Exception.
class InvalidAgeException extends Exception {}
class Student {
    private $name, $age, $department;
    function __construct($n, $a, $d) {
        // Reject age outside 0 to 100.
        if ($a < 0 || $a > 100)
            throw new InvalidAgeException('Age must be between 0 and 100.');
        $this->name=$n; $this->age=$a; $this->department=$d;
    }
}
try {
    echo 'Attempting to create Student with age -5...<br>';
    $student = new Student('Ankita', -5, 'BCA');
} catch (InvalidAgeException $e) {
    echo 'Caught InvalidAgeException: '.$e->getMessage();
}
