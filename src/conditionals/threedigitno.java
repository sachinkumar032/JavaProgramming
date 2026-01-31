package conditionals;
import java.util.Scanner;

public class threedigitno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        if (n > 99 && n <= 999) {
            System.out.println("enter three digit number is: " + n);
        } else {
            System.out.println(+n+" is not three digit number " );
        }

    }
}
