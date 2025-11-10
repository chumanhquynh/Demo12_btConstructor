package Ex5;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circle circle = new Circle(sc.nextDouble());
        Circle circle1 = new Circle(sc.nextDouble());

        System.out.println("Circle 1: ");
        System.out.println("Chu vi: " + circle.cv());
        System.out.println("Dien tich: " + circle.dt());

        System.out.println("Circle 2: ");
        System.out.println("Chu vi: " + circle1.cv());
        System.out.println("Dien tich: " + circle1.dt());


    }
}
