package Lec7;

import java.util.Scanner;

public class B4_RemoveExtraSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        String result = s.trim().replaceAll("\\s+", " ");
        System.out.println("Chuoi sau khi xu ly: " + result);
    }
}
