package conditionals;

import java.util.Scanner;

public class divisibleby5not3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int n=sc.nextInt();
        if (  n%3!=0 && n%5==0){
            System.out.println(n+" is divisible by 5 and not 3");

        }
        else{
            System.out.println("does not meet the condition");
        }
    }
}
