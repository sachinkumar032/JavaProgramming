package conditions.java;
import java.util.Scanner;

public class numbersystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int binary_num=sc.nextInt();
        int ans=0;
        int power=1;
        while(binary_num>0){
            int unit_digit=binary_num%2;//binary to decimal %10
            ans+=(unit_digit*power);
            binary_num/=2;//binary/10
            power*=10;//power*=2

        }
        System.out.println(ans);

    }
}
