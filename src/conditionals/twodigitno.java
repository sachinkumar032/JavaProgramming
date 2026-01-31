package conditionals;
import java.security.spec.RSAOtherPrimeInfo;
import java.util.Scanner;
public class twodigitno {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the number:");
        int n=sc.nextInt();
        if(n>9&&n<=99){
            System.out.println("this is two digit number:"+n);

        }
        else{
            System.out.println("this is not two digit number:"+n);
        }
    }
}
