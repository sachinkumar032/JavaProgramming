package _Arrays;

import java.util.Scanner;

public class repeatingvalue {
    static int repeatingvalue(int[] arr) {
        int n = arr.length;// first repeating value
        int repeatingvalue=-1;// last repeating value

        //iterate over the array
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[j] == arr[i]) {
                   // return arr[i];// update  first
                     repeatingvalue=arr[i];//  update last repeating value


                }

            }

        }
       //return -1;// fisr repeating value
        return repeatingvalue;//return the last repeating value found
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        int[]arr=new int[n];

        System.out.println("enter " +" elements");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();

        }
        //System.out.println( "first repeting repating value is: "+ repeatingvalue(arr));


       System.out.println( "last repeting repating value is: "+ repeatingvalue(arr));
    }
}


