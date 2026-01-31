package _Arrays;

import java.util.Scanner;

import static _Arrays.byloopsarray.printArray;

public class rotateArray {
    static void reverse(int[]arr,int i,int j){
        while(i<j){
            // Swap the elements at indices i and j
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            // Move the indices towards the middle
            i++;
            j--;
        }
    }

    static void rotateInplace(int[]arr, int k){
        int n= arr.length;
        k=k%n;
        reverse(arr,0, n-k-1);
        reverse(arr,n-k, n-1);
        reverse(arr,0, n-1);

    }

    static int[] rotate(int[]arr, int k){
        int n= arr.length;
        k=k%n;
        int[] ans=new int[n];
        int j=0;

        for (int i =n-k; i <n ; i++) {
            ans[j++]=arr[i];

        }
        for (int i =0; i <n-k ; i++) {
            ans[j++] = arr[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("enter " + " elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("enter k: ");
        int k=sc.nextInt();

        System.out.println("original array");
        printArray(arr);
        rotateInplace(arr,k);
       // int[]ans= rotate(arr,k);
        System.out.println("array after rotation");
        //printArray(ans);
        printArray(arr);

    }
}