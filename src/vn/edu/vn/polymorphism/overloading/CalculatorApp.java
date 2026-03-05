package vn.edu.vn.polymorphism.overloading;

public class CalculatorApp {

    static void main() {
        Calculator myCalculator = new Calculator();
//        System.out.println(myCalculator.sum(2, 3));
//        System.out.println(myCalculator.sum(2, 3, 4));

//        System.out.println(myCalculator.sum(5, 7)); // ambiguous error
        System.out.println(myCalculator.sum(5, 7L));
    }
}
