interface Shape {
double area();
}
class Rectangle implements Shape {
double length = 5;
double width = 4;
public double area() {
return length * width;
}
}
class Circle implements Shape {
double radius = 3;
public double area() {
return 3.14 * radius * radius;
}
}
