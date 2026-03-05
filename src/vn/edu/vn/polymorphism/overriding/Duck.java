package vn.edu.vn.polymorphism.overriding;

public class Duck extends Animal {

    @Override
    public void speak() {
        System.out.println("Quack quack...");
    }
}
