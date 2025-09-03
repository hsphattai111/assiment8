/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec7;

import java.util.*;


public class ParseDatafromaURL {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String chuoi = scan.nextLine();
        int pro = chuoi.indexOf("://");
        int domain = chuoi.indexOf("/" ,pro+3);
        System.out.println("Protocol: " + chuoi.substring(0, pro));
        System.out.println("Domain: " + chuoi.substring(pro+3 ,domain));
        System.out.println("Path: " + chuoi.substring(domain));
    }
}
