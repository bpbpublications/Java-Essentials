import mainpackage.MyClass;
import mainpackage.subpackage.SubClass;
public class Test2 {
public static void main(String[] args) {
MyClass obj1 = new MyClass();
SubClass obj2 = new SubClass();
obj1.showMessage();
obj2.printInfo();
}
}