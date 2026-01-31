package codewithharry;
import java.util.Scanner;
public class practiset1q2 {
    public static void main(String[] args) {
        //question2=find out cgpa of subject
        System.out.println("enter a marks ");
        Scanner sc=new Scanner(System.in);
        System.out.println("subject1");
        float a=sc.nextFloat();
        System.out.println("subject2");
        float b=sc.nextFloat();

        System.out.println("subject3");
        float c=sc.nextFloat();
        float sum=(a+b+c)/30;
        System.out.print("total cgpa is ");
        System.out.println(sum);


    }
}
