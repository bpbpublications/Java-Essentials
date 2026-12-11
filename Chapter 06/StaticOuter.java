class StaticOuter {
    static int outerValue = 50;

    static class Inner {
        void display() {
            System.out.println("Static Inner Class: " + outerValue);
        }
    }
}
public class TestStaticInner {
    public static void main(String[] args) {
        StaticOuter.Inner obj = new StaticOuter.Inner();  
        obj.display();
    }
}