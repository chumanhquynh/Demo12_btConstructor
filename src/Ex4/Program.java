package Ex4;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle rectangle = new Rectangle(sc.nextDouble(), sc.nextDouble());
        Rectangle rectangle1 = new Rectangle(sc.nextDouble(), sc.nextDouble());

        System.out.println("HCN 1: " + rectangle.dt());
        System.out.println("HCN 2: " + rectangle1.dt());
    }
}
