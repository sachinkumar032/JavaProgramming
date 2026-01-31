package _Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class reverseArray {

    static int[] reverseArray(int[]arr){
        int n=arr.length;
        int[]ans=new int[n];
        int j=0;

        for (int i =n-1; i >=0 ; i--) {
            ans[j++]=arr[i];

        }
        return ans;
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

        //reverse the array
        int[]ans=reverseArray(arr);
        //// Print the reversed array using Arrays.toString() to display elements
        System.out.println("Reversed array: " + Arrays.toString(ans));
    }


        //print the reverse array manually (without using Array.to string ())
      //  System.out.println("reverse array :");
      //  for (int i = 0; i < arr.length; i++) {
         //   System.out.print(ans[i]+" ");//print each elemente followed by a space

        }

