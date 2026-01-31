package _Arrays;

import java.sql.SQLOutput;
import java.util.Scanner;

public class prefix_sum_1 {

    static void printArray(int[]arr){
        int n=arr.length;
        for (int i = 0; i <n; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static int[] prefixsum(int[]arr){
        int n=arr.length;
        for (int i = 1; i < n; i++) {
           // arr[i]=arr[i]+arr[i-1];
            arr[i]+=arr[i-1];

        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter an array size: ");
        int n=Sc.nextInt();
       int[] arr=new int[n+1];

        System.out.println("enter "+n+" Array is: ");
        for (int i = 1; i <=n; i++) {
          //  arr[0]=0;
            arr[i]=Sc.nextInt();

        }
        System.out.println("input array");
        printArray(arr);

        int[]pref=prefixsum(arr);
        System.out.println("Prefix Sum Array:");
        printArray(pref);

        System.out.println("enter number of Queries ");
        int q=Sc.nextInt();

        while(q-- >0){
            System.out.println("enter range");

            int l=Sc.nextInt();
            int r=Sc.nextInt();



            int ans=pref[r]-pref[l-1];
            System.out.println("sum "+ans);
        }


    }
}
