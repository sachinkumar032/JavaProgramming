package loops;

import java.util.Scanner;
import java.util.Scanner;
public class tableofn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("table of:");
        int n = sc.nextInt();
        for (int i = n; i <= 10 * n; i += n) {
            if (i % n == 0) {
                System.out.println(i);
            }
        }
    }
}
