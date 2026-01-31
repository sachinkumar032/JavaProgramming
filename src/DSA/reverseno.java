package DSA;

import java.util.Scanner;

public class reverseno {
    public static void main(String[] args) {
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=0;
        while(n>0){
            ans=ans*10+n%10;
            n/=10;
        }
        System.out.println("the reverse no. "+n+ " is " +ans);

    }
}
