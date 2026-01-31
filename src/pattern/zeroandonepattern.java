package pattern;

import java.util.Scanner;

public class zeroandonepattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(" enter a number ");
        int n=sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=i ; j++){
              /*  if(i%2!=0){
                    if(j%2!=0)System.out.print(1+" ");

                    else System.out.print(0+" ");

                }
                else{
                    if(j%2==0) System.out.print(1+" ");
                    else System.out.print(0+" ");
                }*/

                // second method
              /*  if((i%2==1&&j%2==1)||(i%2==0&&j%2==0))
                    System.out.print(1+" ");
                else
                    System.out.print(0+" ");*/
             // third mrthod
             if((j+i)%2==0)
                 System.out.print(1+" ");
             else System.out.print(0+" ");

            }
            System.out.println();

        }

    }
}
