package pattern;
import java.util.Scanner;
public class starpyramidmethod2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the number");
        int n = sc.nextInt();
        int nsp = n - 1, nst = 1;//reverse pattern(for triangle pattern nsp=n-1&nst=1
        for (int i = 1; i <= n; i++) {//lines
            for (int j = 1; j <= nsp; j++) {//spaces
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= nst; j++) {//star
                // System.out.print((char)(j+64)+" ");//alphabet

                System.out.print("*" + " ");//stars
                // System.out.print(j+" ");//number
            }
            nsp--;//nsp--for triangle or nst++
            nst += 2;//1 for reverse triangle & 2for pyramid triangle
            System.out.println();
        }
        int nsp1 = 1, nst1 =2*n-3;//nst-4 is also valid


          //  if ( int nsp = 0, nst = n);//reverse pattern(for triangle pattern nsp=n-1&nst=1
            for (int i = 1; i <= n; i++) {//lines
                for (int j = 1; j <= nsp1; j++) {//spaces
                    System.out.print(" " + " ");
                }
                for (int j = 1; j <= nst1; j++) {//star
                    // System.out.print((char)(j+64)+" ");//alphabet

                    System.out.print("*" + " ");//stars
                    // System.out.print(j+" ");//number
                }

                nsp1++;//nsp--for triangle or nst++
                nst1-=2;//1 for reverse triangle & 2for pyramid triangle
                System.out.println();


            }
        }
    }


