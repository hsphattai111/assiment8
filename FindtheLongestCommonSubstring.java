package lec7;

import java.util.*;

public class FindtheLongestCommonSubstring {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        String s1 = scan.nextLine();
        String s2 = scan.nextLine();
        String tam = "";
        if (s1.length() < s2.length()) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
        }
        for (int i = 0; i < s1.length(); i++) {
            for (int j = i + 1; j < s1.length(); j++) {
                String hoang = s1.substring(i, j);
                if (s2.contains(hoang) && hoang.length() > tam.length()) {
                    tam = hoang;

                }
            }
        }

        sb.append(tam);
        System.out.println(sb);
    }
}
 //XCBYDEFZ     ABCDEF
