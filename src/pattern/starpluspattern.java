package pattern;
import java.util.Scanner;


public class starpluspattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int n=sc.nextInt();
        int mid=n/2+ 1;

        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n ; j++) {
               // if(n%2+1==0)
                if((j==mid) ||(i==mid)){
                    System.out.print("* ");
                }


                else{
                    System.out.print("  ");
                }
                System.out.print("");
            }
            System.out.println();

        }


    }


}

