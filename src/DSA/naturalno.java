package DSA;
import java.util.Scanner;
public class naturalno {
    public static void main(String[] args) {
        System.out.println("enter a no.");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
//using while loop
        int sum=0;

        int num=1;

        while(num<=n){
            sum=num+sum;
           // System.out.println(num);
            num++;

            System.out.println(sum);
        }
    }
}
