package methods;
import java.util.Scanner;
public class permutation {
    public static int fact(int x){
        int xfact=1;
        for (int i = 1; i <=x ; i++) {
            xfact*=i;
        }
        return xfact;}

    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
        int n=sc.nextInt();
        int r=sc.nextInt();
        int nfact=fact(n);
       // for (int i = 1; i <=n ; i++) {
       //     nfact*=i;
      //  }
        int n_rfact=fact(n-r);
      //  for (int i = 1; i <=n-r ; i++) {
      //      n_rfact*=i;
      //  }
        int npr=nfact/(n_rfact);
        System.out.println(npr);
    }
}
