package _Arrays;

import java.util.Scanner;
public class D2_transposeMatrix {
// swap matrix only allow in square matrix not other matrix
    static void transposeInplace(int[][] matrix,int r, int c){
        for(int i=0; i<c;i++){
            for(int j=i;j<r; j++){//we use i because we triverse on ith term
                //swap matrix[i][j]
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
    }

    static void printMatrix(int[][]matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
        static int[][]findtranspose(int[][] matrix, int r,int c){
         int[][] ans=new int[c][r];

         for(int i=0;i<c;i++){
             for(int j=0;j<r;j++){
                 ans[i][j]=matrix[j][i];
             }
         }
         return ans;

    }
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter row and column of matrix:");
        int r=Sc.nextInt();
        int c=Sc.nextInt();
        int[][] matrix=new int[r][c];
        int totalElements=r*c;

        System.out.println("enter"+totalElements+" value: ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
               matrix[i][j]=Sc.nextInt();
            }
        }
        System.out.println("input matrix:");
        printMatrix(matrix);

        System.out.println("transpose  of matrix");
        transposeInplace(matrix, r,c);
        printMatrix(matrix );
     //  int[][] ans= findtranspose(matrix,r,c);
      //   printMatrix(ans);
    }
}
