package lec7;
import java.util.*;
public class FormataNumberString {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String so=scan.nextLine();
        StringBuilder sb=new StringBuilder(so);
        
        for(int i=sb.length();i>1;i--)
        {
            sb.insert(i-3, ",");
            i-=2;
        }   
        System.out.println(sb);
    }
}
