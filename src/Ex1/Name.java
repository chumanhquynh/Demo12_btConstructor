package Ex1;

import java.util.Scanner;

public class Name {
    public Name() {
        String fullName;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten cua ban: ");
        fullName = sc.nextLine();
        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Ban cua nhap ten la chuoi rong");
        }
        else {
            System.out.println("Xin chao: " + fullName);
        }
    }
}
