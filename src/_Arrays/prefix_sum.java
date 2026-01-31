package _Arrays;

import java.util.Scanner;

public class prefix_sum {

    static void printArray(int[]arr){
        int n=arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static int[] makeprefixSumArray(int[]arr){
        int n=arr.length;
       // int[]pref=new int[n];
     //   pref[0]=arr[0];// The first element is just the same as the original array


        // Start the loop from 1 since pref[0] is already initialized

        //new formula
        for (int i = 1; i < n; i++) {
            arr[i]=arr[i-1]+arr[i];
           // pref[i]=pref[i-1]+arr[i];// Add previous prefix sum to the current element

        }
        return arr;
       // return pref;
    }
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter the array size");
        int n= Sc.nextInt();
        int arr[]=new int[n];

        System.out.print("enter "+n+" array is: ");
        for (int i = 0; i < n; i++) {
            arr[i]=Sc.nextInt();

        }
        System.out.println("input Array");
        printArray(arr);

        int[]pref=makeprefixSumArray(arr);
        System.out.println("Prefix Sum Array:");
        printArray(pref);

    }
}
