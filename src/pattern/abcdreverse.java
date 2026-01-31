package pattern;
import java.util.Scanner;
public class abcdreverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 1; i <=n ; i++) {


            for (int j = 1; j <=n-i ; j++) {
                System.out.print(" "+" ");
            }
            for (int j = 1; j <=i ; j++) {
                int charCode = ((j - 1) % 26) + 65; // 65 = 'A'
                System.out.print((char)(charCode) + " ");
               // System.out.print((char)(j+64)+" ");


            }

            System.out.println();

        }
    }
}
