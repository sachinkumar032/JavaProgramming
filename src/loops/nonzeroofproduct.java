package loops;

import java.util.Scanner;

public class nonzeroofproduct {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter no:");
            int n = sc.nextInt();
            int product=1;
            if (n == 0) {

            }


            while (n > 0) {
                int lastdigit= n % 10;
                if(lastdigit!=0){//skip  the zero in the digit
                    product*=lastdigit;
                }

                n/=10;
            }
            System.out.println(product+ " digit in number");
        }
    }


