package loops;


public class primeno1to100 {
    public static void main(String[] args) {
       // Scanner sc=new Scanner(System.in);
        //System.out.println("enter a number:");
        //int n= sc.nextInt();
        //for(int i=1;i<=n;){

        for(int i=1;i<=100;i++){//divisible by 3
            if(i%3==0){
                System.out.println(i);
            }
        }
        for(int i=1;i<=100;i++){//even no.
            if(i%2==0){
                System.out.println(i);
            }
        }
        for(int i=1;i<=100;i++){//odd no
            if(i%2==1){
                System.out.println(i);
            }
        }

        }
    }



