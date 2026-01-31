package loops;
import java.util.Scanner;
public class compositeandprime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number:");
        int n = sc.nextInt();
        //first method for composite or prime
       /* for (int i=2; i<n ; i++) {
            if(n%i==0){
                System.out.println(n+" is composite no.");
                break;
            }
            else {
                System.out.println(n+" is prime number");
                break;
            }

        }
        if (n == 1) {
            System.out.println("neither prime or composite");

        }*/
        //2nd method for prime and composite
        boolean flag=false;//false for prime
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
               flag=true;
                break;
            }
        }
        if(n==1)
            System.out.println(n + " neither prime nor composite");
        else if(flag==false)
            System.out.println(n + " is prime no.");
        else
            System.out.println(n + " is composite no.");
    }
}
