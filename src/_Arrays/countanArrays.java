package _Arrays;

import java.util.Scanner;



public class countanArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // count the greater no.
        System.out.println( "enter an size of arrays:");
        int n= sc.nextInt();
        System.out.println("enter comparing no.");
        int m= sc.nextInt();
        int[]arr=new int[n];

        System.out.println("enter "+n+" element");
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();

        }
        int count=0;


        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]>=m){
                count++;

            }
           
        }
        System.out.println(" total no. is greater than "+m+" is :"+count);


    }
}
 