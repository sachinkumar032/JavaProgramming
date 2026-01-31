package pattern;
import java.util.Scanner;
public class numberpattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number &coll ");
        int n = sc.nextInt();

        for (int i = 1; i <=n ; i++) {//row
            for (int j = 1; j <=n; j++){//cols
                System.out.print(i+" ");//if we want 1111 in row first then we print +i in print
            }//if we want 1111 in colum first then we print +j in print

            System.out.println();

        }


    }
}
