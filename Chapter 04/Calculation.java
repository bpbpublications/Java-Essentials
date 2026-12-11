class Calculation {
    void area() {
        System.out.println("No dimensions provided.");
    }
    void area(int side) {
        System.out.println("Area of square: " + (side * side));
    }
    void Area(int length, int width) {
        System.out.println("Area of rectangle: " + (length * width));
    }
    public static void main(String[] args) {
        Calculation calc = new Calculation();
        calc.area();             
        calc.area(5);            
        calc.area(4, 6);         
    }
}