interface Keyboard {
void type();
}
class WiredKeyboard implements Keyboard {
public void type() {
System.out.println("Typing using wired keyboard");
}
}
class Computer {
Keyboard keyboard;
Computer(Keyboard keyboard) {
this.keyboard = keyboard;
}
void start() {
keyboard.type();
}
}