package _Arrays;

import com.sun.jdi.IntegerValue;

import java.util.Scanner;

public class secondmax {

    static int findmax(int[]arr){
        int mx=Integer.MIN_VALUE;
        for(int i =0; i<arr.length;i++){
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
    static int secondmax(int[] arr){
        int mx=findmax(arr);

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==mx){
                arr[i]= Integer.MIN_VALUE;
            }

        }
        int secondmax=findmax(arr);
       // if(secondmax!=-1){
           // System.out.println("second max element:"+secondmax);
       // }
        return secondmax;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int[]arr=new int[n];

        System.out.println("enter " +" elements");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();

        }


       System.out.println( "second max number is: "+secondmax(arr));
    }
}
