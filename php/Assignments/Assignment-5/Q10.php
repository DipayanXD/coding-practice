<?php
date_default_timezone_set('Asia/Kolkata');
// Trait shares one method between unrelated classes.
trait Loggable {
    function logActivity($action) {
        return '['.date('Y-m-d H:i:s')."] Action: $action";
    }
}
class Student { use Loggable; }
class Course { use Loggable; }
echo 'Student log: '.(new Student())->logActivity('Registered').'<br>';
echo 'Course log: '.(new Course())->logActivity('New enrollment');
