/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec7;

import java.util.*;
public class CapitalizeaProperName {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Nhap chuoi: ");
        String ten=scan.nextLine().trim();
        String[] words = ten.split("\\s+");
        for(int i=0;i<words.length;i++)
        {
          words[i]=  words[i].substring(0,1).toUpperCase()+words[i].substring(1).toLowerCase();
        }
        for(String i:words)
        {
            System.out.print(i.toString()+" ");
        }
    }
}
