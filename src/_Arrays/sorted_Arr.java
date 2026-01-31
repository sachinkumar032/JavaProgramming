package _Arrays;

import java.util.Scanner;

public class sorted_Arr {


     static void printArray(int[]arr){
         int n=arr.length;
         for (int i = 0; i < n; i++) {
             System.out.print(arr[i]+" ");
         }
         System.out.println();
     }
    /* static void swap(int[]arr, int i, int j){
         int temp=arr[i];
         arr[i]=arr[j];
         arr[j]=temp;
     }
     static void sortZeroesAnsOnes(int[] arr){
         int n=arr.length;
         int zeroes=0;
         //count number of zeroes
         for(int i=0;i<n;i++){
             if(arr[i]==0){
                 zeroes++;
             }
         }

         //0-zeroes-1:0,zeroes to n-1:1
         for(int i=0; i<n; i++){
             if(i<zeroes){
                 arr[i]=0;
             }else{
                 arr[i]=1;
             }
         }
     }*/
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter the size of an array");
        int n=Sc.nextInt();
        int[]arr=new int[n];

        System.out.print("enter "+n+" array is :");
        for (int i = 0; i <n ; i++) {
           arr[i]=Sc.nextInt();

        }
      //  System.out.print("original array: ");
        printArray(arr);
        //sortZeroesAnsOnes(arr);
      //  System.out.print("sorted array: ");
       // printArray(arr);

    }
}
