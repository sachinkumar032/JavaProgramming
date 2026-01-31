package _Arrays;

import java.util.Scanner;

public class prefix2D_Array {
    static int findsum(int[][]matrix,int l1,int r1,int l2, int r2){
        int sum=0;

        for (int i =l1; i <=l2 ; i++) {
            for (int j = r1; j <= r2; j++) {
                sum+=matrix[i][j];

            }

        }
        return sum;
    }
    //rectangle sum of prefix array
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("enter number of rows and columns of matrix");
        int r = Sc.nextInt();
        int c = Sc.nextInt();
        int[][] matrix = new int[r][c];
        int totalElements = r * c;
        System.out.println("enter " + totalElements + "values");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = Sc.nextInt();
            }
        }
        System.out.println("enter rectangle boundaries l1,r1,l2,r2");
        int l1=Sc.nextInt();
        int r1=Sc.nextInt();
        int l2=Sc.nextInt();
        int r2 =Sc.nextInt();

        System.out.println("rectangle sum "+findsum(matrix,l1,r1,l2,r2));
    }
}
