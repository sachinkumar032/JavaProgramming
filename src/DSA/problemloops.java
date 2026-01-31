package DSA;

import java.util.Scanner;

public class problemloops {
    public static void main(String[] args) {
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        //reverse order
        int num = 0;

        while(n>0){
            num=num * 10 + n % 10;
            n /=10;
        }
        System.out.println(num);
    }
}
