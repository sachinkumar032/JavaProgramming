package pattern;

import java.util.Scanner;

public class alphabetpattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number ");
        char ch = (char)sc.nextInt();


        for (int i = 1; i <=ch ; i++) {
            for (int j = 1; j <=ch; j++){
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();

        }


    }
 }

