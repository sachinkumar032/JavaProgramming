package _Arrays;

import java.util.Arrays;
import java.util.Scanner;
//taking array input in java
public class byloopsarray {
    static int[] smallestAndlargest(int[]arr){
        Arrays.sort(arr);
        int[] ans={ arr[0],arr[arr.length-1]};
        return ans;
    }

    /*static void smallestAndlargest(int[]arr){
        Arrays.sort(arr);
        for (int i = 0; i <arr.length ; i++) {
            System.out.print ( arr[i]+" " );
        }
    }*/
    //check condition is sorted or not
    static boolean issorted(int[] arr) {
        boolean check = true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                //not sorted
                check = false;
                break;
            }
        }
      return check;
    }


    static int countgreaterx(int[]arr, int x){
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>x){
                count++;
            }
        }
        return count;

    }

    static int lastOcurence(int[]arr, int x){
        int lastindex=-1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x){
                lastindex=i;
            }
        }
        return lastindex;
    }
    static int countOcurence(int[]arr, int x){
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                count++;
            }
        }
        return count;

    }
    
    static void printArray(int[]arr){
        for (int i = 0; i <arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter size of array");
        int n=sc.nextInt();
        int[] arr= new int[n];

        System.out.print("enter array "+ "elements");
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

        }
      //  for (int i = 0; i < arr.length; i++) {
      //      System.out.print(arr[i]+" ");
      //  }
       // System.out.println("original arry");
        // printArray(arr);


       //changing some value of arr_2
       // int[]arr_2= Arrays.copyOf(arr, 2);
      //  int[]arr_2=arr.clone();//use for clonnig no or copying that
      //  int[]arr_2= Arrays.copyOfRange(arr,1, 4);
       // System.out.println("copied arr_2");
      //  printArray(arr_2);


        //changing some value of arr_2
      /*  arr_2[0]=0;
        arr_2[1]=0;

        System.out.println("original array after changing arr_2");
        printArray(arr);

        System.out.println("copied array to after changing the arr_2");
        printArray(arr_2);*/
      //  System.out.println("count occurence in array");


       // System.out.println("count of x:"+ countOcurence(arr, x));

       /* System.out.println(" lastoccurence in array");
        int x=sc.nextInt();
        System.out.println("lastoccurence of x:"+ lastOcurence(arr, x));

        System.out.println(" countgreater in array");

        System.out.println("countgreater of x:"+ countgreaterx(arr, x));*/

      //  System.out.println("is sorted:"+ issorted(arr));
        smallestAndlargest(arr);
        int[] ans= smallestAndlargest(arr);
        System.out.println("smallests:"+ans[0]);
        System.out.println("largest:" +ans[1]);





    }
}
