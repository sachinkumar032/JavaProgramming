package conditionals;
import java.util.Scanner;
public class makeatriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the first side of triangle");
        int a= sc.nextInt();
        System.out.println("enter the second side of triangle");
        int b= sc.nextInt();
        System.out.println("enter the first side of triangle");
        int c= sc.nextInt();
        if(a+b>c && a+c>b && b+c>a){
            System.out.println("valid triangle");
        }
        else{
            System.out.println("invalid triangle");
        }
    }
}
