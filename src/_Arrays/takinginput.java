package _Arrays;



import java.util.Scanner;

public class takinginput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size:");
        int n =sc.nextInt();
        int[]arr= new int[n];
        //input
        System.out.println("enter array element");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //output
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }

}


