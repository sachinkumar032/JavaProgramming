package pattern;

import java.util.Scanner;

public class ultanumberalphabet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        int m = sc.nextInt();

        //int n = sc.nextInt();
        for (int i = 1; i <= m; i++) {//rows
            for (int j = 1; j <=m+1-i; j++) {//coloumn
                if(i%2!=0)
                    System.out.print((char)(j+64)+" ");
                else{
                    System.out.print(i+" ") ;
                }
        }
            System.out.println();
    }

}
}
