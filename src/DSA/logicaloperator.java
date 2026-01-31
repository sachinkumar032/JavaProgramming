package DSA;
import java.util.Scanner;
public class logicaloperator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      int p=10,q=3,r=1;
      //AND OPERATOR
        System.out.println(p>q&&p>r);
        System.out.println(p>q&&p<r);
        //OR OPERATOR
        System.out.println(p<q||p>r);
        System.out.println(p>q||p<r);
        System.out.println(p<q||p<r);
        //NOT OPERATOR
        System.out.println(!(p>r));
    }
}
