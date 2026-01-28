package Lec7;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class B7_ExtractNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(s);

        System.out.print("Cac so trich xuat duoc: ");
        while (matcher.find()) {
            System.out.print(matcher.group() + " ");
        }
    }
}
