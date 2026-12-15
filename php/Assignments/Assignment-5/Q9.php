<?php
class Student {
    // Class constant has the same value for every object.
    const COLLEGE_NAME = 'Techno Main Salt Lake';
}
$student = new Student();
echo 'Via class name: '.Student::COLLEGE_NAME.'<br>';
echo 'Via object: '.$student::COLLEGE_NAME;
