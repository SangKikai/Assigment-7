package Lec7;

import java.util.Scanner;

public class B3_ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        String reversed = new StringBuilder(s).reverse().toString();
        System.out.println("Chuoi dao nguoc: " + reversed);
    }
}
