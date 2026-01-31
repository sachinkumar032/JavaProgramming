package conditionals;
import java .util.Scanner;

public class costandsellingprice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the cost price:");
        int cp=sc.nextInt();
        System.out.println("enter the selling price:");
        int sp=sc.nextInt();


        if(sp>cp){
            System.out.println(sp-cp);
            System.out.println(" you made a profit:"+(sp-cp));

        }
        if(cp>sp){

            System.out.println(" you incurred a lose:"+(cp-sp));



        }
    }
}
