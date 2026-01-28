package Lec7;

import java.util.Scanner;

public class B1_CountCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        System.out.println("So ky tu trong chuoi: " + s.length());
    }
}
