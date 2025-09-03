package lec7;
import java.util.*;
public class StringCompression {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String chuoi=scan.nextLine();
        StringBuilder sb=new StringBuilder();
        int dem=1;
        char ch = chuoi.charAt(0);
        for(int i=0;i<chuoi.length();i++)
        {
            if(chuoi.charAt(i)==ch)
            {
                dem++;
            }else {
                
                sb.append(ch);
                sb.append(dem);
                ch=chuoi.charAt(i);
                dem=1;
            }
        }
            System.out.println(sb);
    }
}
