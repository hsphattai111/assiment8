/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec7;
import java.util.*;
public class WordsinaSentence {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Nhap chuoi: ");
        String chuoi=scan.nextLine();
        StringBuilder sb=new StringBuilder();
        String[] words = chuoi.split(" ");
        for(int i=words.length-1;i>=0;i--)
        {
            sb.append(words[i]+" ");
        }
        System.out.println(sb);
      //  System.out.println(words.toString());
    }
}
