package conditionals;
import java.util.Scanner;

public class nestedif {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
      /*  if(n%5==0||n%3==0){
            if(n%15!=0){
                System.out.println("divisibe by 5 or 3 but not 15");
            }
            else{
                System.out.println("not matched the condition");
            }


        }
        else{
            System.out.println("not matched the condition ");
        }*/
        if(n%15!=0&&(n%3==0||n%5==0)){
            System.out.println("divisible by 5 and 3 but not 15");
        }
        else{
            System.out.println("not matched the condition ");

        }

    }



}
