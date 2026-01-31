package _Arrays;

import java.util.Scanner;

public class D2_Array {

    static void printArray(int[][] arr){
        System.out.println("input array is: ");
        for (int i = 0; i < arr.length; i++) {//row
            for (int j = 0; j < arr[i].length; j++) {//column
                System.out.print(arr[i][j]+"  ");

            }
            System.out.println( );
        }
    }
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);

        System.out.print("enter rows: ");
        int r=Sc.nextInt();
        System.out.print("enter coloum: ");
        int c=Sc.nextInt();
        int[][]arr=new int[r][c];// total=r*c

        // int n=Sc.nextInt();
       System.out.println("enter "+r*c+" array");
        for (int i = 0; i < r; i++) {//row
            for (int j = 0; j < c; j++) {
                arr [i][j]=Sc.nextInt();

            }

        }
        printArray(arr);

    }
}
