package conditionals;
import java.util.Scanner;

public class greaterofthem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a  first number");
        int a= sc.nextInt();
        System.out.println("enter the second number");
        int b= sc.nextInt();
        System.out.println("enter the third number");
        int c= sc.nextInt();
        if(a>b){
            if(a>c){
                System.out.println(a+"is greater no");
            }
            else{
                System.out.println(c+" is greater no.");
            }
        }
         else if(b>c){
            System.out.println(b+" is greater no.");
        }
        else{
            System.out.println(c+" is greater no.");
        }

    }

}
