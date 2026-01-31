package codewithharry;

public class ch2operators {
    public static void main(String[] args) {

        //precedency rule and associative rule
       // int a= 35*2-80/2;//cause multiply have higher precedency as campare to divide
       // int a=80/2-35*2;//cause they go" left to right " form
       // System.out.println(a);

       // quick quize
      //  question 1st
      //  int a= 8 ;
      //  int b=9;
       // int c=b-a/2;
       // int c=a/2-b;// left to right

        // ans is 5 because they first divide and than subtracted due to precedency rule
       // if this equation is write in the form of c=a/2-b its output comes -5
       // System.out.println(c);


float a=4;
        float b=5;
        float  c=6;
        float  d=(b*b-4*a*c)/(2*a);
        System.out.println(d);//ans is



    }
}
