package _Arrays;

import java.util.Scanner;

import static _Arrays.byloopsarray.printArray;

public class swaping2num {

    static void swapInArray (int[]arr, int i, int j){
         int temp= arr[i];//store the value at index i
        arr [i]=arr[j];//assign the value at index j to index i
        arr [j]=temp;//assign the value of temp (original value at index i) to index j
    }

    static void reverseArray(int[]arr){
        int i=0,j=arr.length-1;

        while(i<j){
            swapInArray(arr,i,j);//swap element at indices i and j
            i++;//increament i
            j--;// decreament j
        }

    }

    static void swap(int a, int b){
      //  System.out.println("original value before swap");
        //System.out.println("a: "+a);
        //System.out.println("b: "+b);

       // int temp= a;//temp=9
       // a=b;//a=3
       // b=temp;//b=5

        //second method of swaping
        // O=original, C=changed
       // a=a+b;//ac=ao+bo
      //  b=a-b;//bc=ac-bo;
      //  a=a-b;//ac=ac-bc
      //  System.out.println(" value after swap");
        //System.out.println("a: "+a);
        //System.out.println("b: "+b);
        //a=3, b=9


    }
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter array size:");
        int n=Sc.nextInt();
        int[]arr=new int[n];

        System.out.println("enter "+n+" element");
        for (int i = 0; i < n; i++) {
            arr[i]=Sc.nextInt();
        }

    /*    System.out.print("enter a number: ");
        int a=Sc.nextInt();

        System.out.print("enter a second: ");
        int b=Sc.nextInt();
        int[]arr={1, 2, 3, 4, 5};
         swap(a,b);*/

        reverseArray(arr);//reverse the array
        printArray(arr);//print the reverse array




    }
}
