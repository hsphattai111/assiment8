/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec7;

import java.util.*;
public class FindtheLongestWordinaSentence {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String chuoi=scan.nextLine();
        String[] mang = chuoi.split(" ");
        String lonhat=mang[0];
        for(int i=0;i<mang.length;i++)
        {
            
            if(lonhat.length()<mang[i].length())
            {
                lonhat=mang[i];
            }
        }
        System.out.println(lonhat);
    }
}
