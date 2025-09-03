package lec7;

import java.util.*;
public class CountWordsinaString {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String chuoi=scan.nextLine().trim();
        String[]mang=chuoi.split("\\s+");
        System.out.println(mang.length);
        
    }
}
