package vn.edu.vn.polymorphism.overloading;

public class Calculator {

//    public int sum(int a, int b) {
//        return a + b;
//    }

    public int sum(int a, int b, int c) {
        return a + b + c;
    }

    public long sum(int a, long b) {
        System.out.println("sum3");
        return a + b;
    }

    public long sum(long a, int b) {
        System.out.println("sum4");
        return a + b;
    }
}
