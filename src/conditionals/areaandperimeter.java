package conditionals;
import java.util.Scanner;

public class areaandperimeter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        System.out.println("enter the length");
        int l=sc.nextInt();
        System.out.println("enter the breath");
        int b=sc.nextInt();
        int area=l*b;

        System.out.println("area is :"+l*b);
        int perimeter=2*(l+b);





        System.out.println("perimeter is :"+2*(l+b));

        if(area>perimeter){
            System.out.println("area is greater than perimeter is:"+(area-perimeter));
        }



        else{
            System.out.println("perimeteris greater than area is:"+(perimeter-area));



        }

    }
}
