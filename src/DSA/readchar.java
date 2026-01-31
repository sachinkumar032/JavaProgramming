package DSA;
import java.util.Scanner;
public class readchar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a character");

        char ch=sc.next().charAt(1);
        System.out.println("read character  "+ch);
    }
}
