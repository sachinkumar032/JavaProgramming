package codewithharry;

public class arraylenghth {
    public static void main(String[] args) {
      //  int[]marks={58,4,333333,98};
       // float[]marks={58.0f,4.5f,33.3333f,98};
      //  String[]student={"sachin","rahul","mandal","shubham"};
     //   System.out.println(student.length);
      //  System.out.println(student[3]);



        int[]marks={58,40,33,98,69,};
       // System.out.println(marks.length);
        System.out.println("displaying an array in naive form");
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        System.out.println("displaying an array in loop  form");
        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
        }
//using for loop in array
        System.out.println("displaying an array in reverse for loop  form");
        for(int i= marks.length-1;i>=0;i--) {
            System.out.println(marks[i]);
        }
        //displaying an array (for each loop) in array
        System.out.println("displaying an array in  for each loop  form");
        for(int element:marks) {
            System.out.println(element);
        }
    }
}



