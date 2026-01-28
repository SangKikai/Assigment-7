package Lec7;

import java.util.Scanner;

public class B6_ReplaceWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        System.out.print("Nhap tu can thay: ");
        String oldWord = sc.nextLine();

        System.out.print("Nhap tu thay the: ");
        String newWord = sc.nextLine();

        String result = s.replace(oldWord, newWord);
        System.out.println("Chuoi moi: " + result);
    }
}
