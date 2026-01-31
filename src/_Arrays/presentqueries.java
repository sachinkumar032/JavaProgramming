package _Arrays;

import java.util.Scanner;

public class presentqueries {

    static int[] makefrequencyArray(int[] arr){
        int[] freq= new int[100005];

        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
            
        }
        return freq;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int[]arr=new int[n];

        System.out.println("enter " +" elements");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        int[] freq=makefrequencyArray(arr);
        System.out.println("enter number of queries");
        int q=sc.nextInt();

        while(q>0){
            System.out.println("enter number to be searched");
            int x= sc.nextInt();
            if(freq[x]>0){
                System.out.println("yes");

            }else{
                System.out.println("NO");
            }

            q--;
        }




    }
}
