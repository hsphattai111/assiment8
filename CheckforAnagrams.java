/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec7;

import java.util.*;

/**
 *
 * @author SANG29
 */
public class CheckforAnagrams {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s1 = scan.nextLine().trim().toLowerCase();
        String s2 = scan.nextLine().trim().toLowerCase();
        if (s1.length() == s2.length()) {  
            char[] myArray = s1.toCharArray();
        char[] myArray2 = s2.toCharArray();
        Arrays.sort(myArray);
        Arrays.sort(myArray2);
            if (myArray.equals(myArray2) ) {
                System.out.println("dung");
            }else System.out.println("sai");
        }
    }
}
