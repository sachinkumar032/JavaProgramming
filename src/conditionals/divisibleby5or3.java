package conditionals;

import java.util.Scanner;

public class divisibleby5or3 {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the number:");
            int n=sc.nextInt();
            if (  n%3==0 || n%5==0){
                System.out.println(n+" is divisible by 5 or 3");

            }
            else{
                System.out.println("does not meet the condition");
            }
        }
    }


