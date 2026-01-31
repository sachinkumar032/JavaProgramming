package conditionals;
import java.util.Scanner;

public class youghestone {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the ram age");
        int ram= sc.nextInt();
        System.out.println("enter the shyam age");
        int shyam= sc.nextInt();

        System.out.println("enter the raju age");
        int raju= sc.nextInt();
        if(ram> shyam&&ram>raju){
            System.out.println(" ram age is greater than  shyam and raju");
        }
        else if( shyam>raju && shyam>ram){
            System.out.println(" shyam age is greater than  ram and raju");
        }
        else{
            System.out.println(" raju age is greater than  shyam and ram");
        }
    }
}



