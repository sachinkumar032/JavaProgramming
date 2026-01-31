package loops;

import java.util.Scanner;

public class sumofevendigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no:");
        int n = sc.nextInt();
        int product=1;
        if (n == 0) {

        }


        while (n > 0) {
            int lastdigit= n % 10;
            if(lastdigit%2==0&& lastdigit!=0){//skip  the odd number and zero in the digit
                product*=lastdigit;
            }

            n/=10;
        }
        System.out.println(product+ " digit in number");
    }
}




