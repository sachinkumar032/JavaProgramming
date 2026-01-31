package DSA;
import java.util.Scanner;
public class takinginput {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
       // System.out.println("enter your name");
       // String name=sc.next();//next only print one word in a whole line ("sachin kumar" they only print sachin )but nextline print whole sentence in a line
       // System.out.println(name);

        System.out.println("enter your name");
        String name=sc.nextLine();//next only print one word in a whole line ("sachin kumar" they only print sachin )but nextline print whole sentence in a line
        System.out.println(name);
    }

}
