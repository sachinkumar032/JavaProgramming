package conditionals;
import java.util.Scanner;

public class greaterno {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int a= sc.nextInt();
        System.out.println("enter the second number");
        int b= sc.nextInt();
        System.out.println("enter the third number");
        int c= sc.nextInt();
        if(a>b&&a>c){
            System.out.println("enter number "+a+" is greater than "+b+" and" +c);
        }
        else if(b>c&&b>a){
            System.out.println("enter number "+b+" is greater than" +a+ "and"+c);
        }
        else{
            System.out.println("enter number "+c+" is greater than "+ a+" and " +b);
        }
    }
}
