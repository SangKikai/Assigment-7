package Lec7;

import java.util.Scanner;

public class B2_CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine().trim();

        if (s.isEmpty()) {
            System.out.println("So tu: 0");
        } else {
            String[] words = s.split("\\s+");
            System.out.println("So tu: " + words.length);
        }
    }
}
