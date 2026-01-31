package methods;

import java.util.Scanner;

public class basicmethods {
    public  static void SayMyName(){
        System.out.println("Gutam");
    }

    public static void add(int i , int z){
        int sum = i + z;
        System.out.println(sum);
    }

    public static  int mul(int x , int y){
        int mul = x*y;
        return mul;

    }

    static  String sayname(){
        String name = "Sachin";
        return name;



    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        SayMyName();
        for (int i = 0; i < 5 ; i++) {
            System.out.println("hello");
        }
        SayMyName();

        add(a,b);

        int x = mul(a,b);
        System.out.println(x);
        System.out.println(mul(a,b));

        System.out.println(sayname());
    }

}
