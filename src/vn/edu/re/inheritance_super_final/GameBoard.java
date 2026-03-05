package vn.edu.re.inheritance_super_final;

public class GameBoard {

    static void main() {
        Monster m1 = new Dragon("Black Dragon");
        System.out.println(m1.name);
        System.out.println(m1.hp); // 1000

        Monster m2 = new Dragon("Red Dragon");
        System.out.println(m2.name);
        System.out.println(m2.hp); // 500
    }
}
