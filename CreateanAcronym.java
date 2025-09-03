package lec7;
import java.util.*;
public class CreateanAcronym {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String chuoi=scan.nextLine();
        String[] mang=chuoi.split(" ");
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<mang.length;i++)
        {
            sb.append(mang[i].charAt(0));
        }
        System.out.println(sb);
    }
}
