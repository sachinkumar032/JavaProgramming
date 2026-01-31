package DSA;
import java.util.Scanner;
public class forloopnatural {
    public static void main(String[] args) {
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int num=1;num<=n;num++){
            sum=sum+num;
            //System.out.println(num);
        }System.out.println(sum);


    }
}
