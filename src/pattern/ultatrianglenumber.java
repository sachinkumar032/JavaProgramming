package pattern;

import java.util.Scanner;

public class ultatrianglenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        int m = sc.nextInt();

        //int n = sc.nextInt();
        for (int i = 1; i <= m; i++) {//rows
            for (int j = 1; j <=m+1-i; j++) {//coloumn
                System.out.print(j);
            }
            System.out.println();
        }
    }

}

