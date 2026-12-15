<?php
// Abstract Shape cannot be instantiated directly.
abstract class Shape {
    abstract public function calculateArea();
}
class Circle extends Shape {
    function __construct(private $radius) {}
    function calculateArea() { return 3.1416 * $this->radius ** 2; }
}
class Rectangle extends Shape {
    function __construct(private $width, private $height) {}
    function calculateArea() { return $this->width * $this->height; }
}
echo 'Circle area: '.round((new Circle(5))->calculateArea(), 2).'<br>';
echo 'Rectangle area: '.(new Rectangle(6, 4))->calculateArea().'<br>';
// Catch PHP's error to demonstrate forbidden instantiation safely.
try { new Shape(); }
catch (Error $e) { echo $e->getMessage(); }
