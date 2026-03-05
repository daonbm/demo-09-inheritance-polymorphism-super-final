package vn.edu.vn.polymorphism.overriding;

public class ZooManagementApp {

    static void main() {
        Animal miu = new Cat();
        miu.speak(); // "Speak something" or "Meow meow" -> "Meow meow"

        Animal donan = new Duck();
        donan.speak(); //  "Speak something" or "Quack quack" -> "Quack quack"
    }
}
