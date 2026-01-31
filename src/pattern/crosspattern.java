package pattern;
import java.util.Scanner;
public class crosspattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n ; j++) {
                if(i+j==n+1||i==j){
                    //cross abcd
                   // System.out.print((char) (j+64)+"");
               // }
                    //for cross number
              //  System.out.print(j+"");
           // }
                    //for cross star
            System.out.print("*"+"");
        }



                else{
                    System.out.print("  ");
                }

            }
            System.out.println();
        }

    }
}
