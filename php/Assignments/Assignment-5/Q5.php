<?php
// Interface requires both unrelated classes to implement pay().
interface Payable { public function pay($amount); }
class Employee implements Payable {
    function pay($amount) { echo "Salary of Rs.$amount paid to employee.<br>"; }
}
class Vendor implements Payable {
    function pay($amount) { echo "Invoice of Rs.$amount settled with vendor."; }
}
(new Employee())->pay(50000);
(new Vendor())->pay(12000);
