package DSA;
import java.util.Scanner;

public class binarynumber {
    public static void main(String[] args) {
        System.out.println("enter the binary number");
        Scanner sc=new Scanner(System.in);
        int binary_num=sc.nextInt();
        int num=0;
        int pw=1;//power of 2

        while(binary_num>0){
           int unitdigit=binary_num%10;
           num+=unitdigit*pw;
            binary_num/=10;
            pw*=2;



        }
        System.out.println(num);

    }
}
