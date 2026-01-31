package DSA;
import java.util.Scanner;
public class ifelseif {
    public static void main(String[] args) {
        System.out.println("Enter the age :");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if (age <= 12 ) {
            System.out.println("child");
        }
        else if (age > 12 && age < 18)
        {
            System.out.println("teenager");
        }
        else
        {
            System.out.println("adult");
        }
    }
}