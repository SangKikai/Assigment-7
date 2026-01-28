package Lec7;

import java.util.Scanner;

public class B5_CountCharacterOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        System.out.print("Nhap ky tu: ");
        char c = sc.next().charAt(0);

        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == c) {
                count++;
            }
        }

        System.out.println("So lan xuat hien: " + count);
    }
}
