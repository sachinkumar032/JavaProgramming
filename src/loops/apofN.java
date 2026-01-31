package loops;
import java.util.Scanner;
public class apofN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("number of AP term:");
        int n = sc.nextInt();
        //ap is 1,3,7,.....n(an=2n-1)
       /* for (int i = 1; i <= 2*n-1; i +=2) {
            System.out.print(i+"  ");
        }*/


        //hw AP is 4,7,10,13.....n( an=3n+1)
       /* for (int i = 4; i <= 3*n+1; i +=3) {
            System.out.print(i+"  ");
        }*/
        //second method
        //hw AP is 4,7,10,13.....n
       /* int a=4,d=3;
        for (int i = 4; i <= 3*n+1; i +=3) {
            System.out.print(i+"  ");
            a+=d;
        }*/
        //gp is 1 2 4 8....n
        int a = 1, r = 2;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            a *= r;

        }
        //GP is 3,12,48.........n
        int b = 3, R = 4;
        for (int i = 1; i <= n; i++) {
            System.out.println(b + " ");
           b *= R;

        }

    }
}


