package conditionals;
import java.util.Scanner;
public class greaterage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the ram age");
        int ram= sc.nextInt();
        System.out.println("enter the shyam age");
        int shyam= sc.nextInt();

        System.out.println("enter the raju age");
        int raju= sc.nextInt();

        if(ram>shyam){
            if(ram>raju){
                System.out.println("ram is younger");

            }
            else{
                System.out.println("raju is younger");
            }


        }
        else if(shyam>raju){
            System.out.println( " shyam is younger");

        }
        else{
            System.out.println( "raju is younger");
        }



       {

        }
    }
}
