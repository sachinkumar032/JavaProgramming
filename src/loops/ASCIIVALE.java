package loops;
import java.util.Scanner;
public class ASCIIVALE {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a character:");
        char ch= (char) sc.nextInt();

        for (int j =65; j <+ch ; j++) {
            System.out.println(j+""+(char)j);

        }
        for (int i =97; i <+ch ; i++) {
            System.out.println(i+""+(char)i);

    }
}
}
