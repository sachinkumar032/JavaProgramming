package _Arrays;

import java.util.Scanner;
public class prefixsum_2 {
    // partition in equal sum or prefixSum

    static int findArraySum(int[]arr){
        int totalsum=0;
        for (int i = 0; i < arr.length; i++) {
            totalsum+=arr[i];
        }
        return totalsum;

    }
    static boolean equalSumPartition(int[]arr){
        int totalsum=findArraySum(arr);

        int prefSum=0;
        for (int i = 0; i < arr.length; i++) {
            prefSum+=arr[i];
            int suffixSum=totalsum-prefSum;
            if(suffixSum==prefSum){
                return true;
            }

        }return false;

    }

    static void  printArray(int[]arr){
        int n=arr.length;
        for (int i = 0; i <n; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size: ");
        int n=sc.nextInt();
        int[]arr=new int[n];

        System.out.println("enter "+n+" array is: ");
        for (int i = 0; i < n; i++) {
           arr[i]=sc.nextInt();

        }
        System.out.println("equal partition possible: "+equalSumPartition(arr));
        printArray(arr);
    }
}
