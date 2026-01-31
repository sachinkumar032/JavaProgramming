package _Arrays;

import java.util.Scanner;

public class D2Array_addition {

    //multiplication of matrix
    static void multiply (int[][] a, int r1, int c1,int[][]b,int r2, int c2){
        if(c1!=r2){
            System.out.println("wrong Input- multiplication not possible");
            return;
        }
        int[][] mul= new int[r1][c2];
        for (int i = 0; i < r1; i++) {// rows number
            for (int j = 0; j < c2; j++) {//column number
                for(int k=0; k<r1; k++){//because in multiplication we multiply [r1*c1]*[r2*c2]=c1*r2 and they triverse from whole system.
                    /*
                    i=1, j=0
                    multiplication=ith row of a* jth col of b
                     */
                    mul[i][j]+=(a[i][k]*b[k][j]);
                }
            }
        }
        System.out.println("multiplication of 2 matrices");
        printmatrix(mul);

    }
    static void add(int[][]a, int r1, int c1, int[][]b, int r2, int c2){
        if (r1!=r2||c1!=c2){
            System.out.println("Wrong Input- addition not possible");
            return;
        }
        int[][] sum= new int[r1][c1];
        for (int  i = 0;  i < r1;  i++) {
            for (int j = 0; j < c1; j++) {
                sum[i][j]=a[i][j]+b[i][j];
              }
        }
        printmatrix(sum);


    }
    static void printmatrix(int[][]arr){
        System.out.println("sum of matrix 1 and 2: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+" ");

            }
            System.out.println( );
        }
    }
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter number of row & column of matrix 1");
        int r1=Sc.nextInt();
        int c1=Sc.nextInt();
        int[][] a=new int[r1][c1];

        System.out.println("enter matrix values  ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j <c1; j++) {
              a[i][j]=Sc.nextInt();
            }
        }
        System.out.println("enter number of rows and columns of matrix 2");
        int r2=Sc.nextInt();
        int c2=Sc.nextInt();
        int[][] b=new int[r2][c2];
        System.out.println("Enter matrix values");
        for (int i = 0; i <r2 ; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j]=Sc.nextInt();
            }
        }
        System.out.println("matrix 1");
        printmatrix(a);
        System.out.println("matrix 2");
        printmatrix(b);
        add(a,r1 ,c1,b,r2,c2);
        multiply(a,r1 ,c1,b,r2,c2);

    }
}
