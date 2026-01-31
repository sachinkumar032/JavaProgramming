package _Arrays;

class _arraysexample{
    void position (){
        int[]arr={4,3,5,8,2,6,2,7};
        int x=2;
         int ans=-1;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]==x)
            {
                ans = i;
                break;
            }

        }
        System.out.println("found "+x+" at index "+ ans);
    }
    void greater(){
        int[] arr={ 3,7,4,8,2,9};
        int ans=0;
        for (int i = 0; i < arr.length; i++) {
           if(arr[i]>i);
           ans=arr[i];

        }
        System.out.println(ans);
    }
    void loop(){
        int[] arr={1,2,3,15};
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
        }
        System.out.println(sum);
    }

    void multiArrays(){
      //  int[][] =new int[4][3];
        int[][] arr={{34,56,46},{12,45,67},{39,26,61}};


        System.out.println(arr[0][0]);//34
        System.out.println(arr[0][1]);//56
        System.out.println(arr[0][2]);//46

        System.out.println(arr[1][0]);//12
        System.out.println(arr[1][1]);//45
        System.out.println(arr[1][2]);//67

        System.out.println(arr[2][0]);//39
        System.out.println(arr[2][1]);//26
        System.out.println(arr[2][2]);//61

    }


    void demoArrays(){
        int[]ages=new int[3];
        float[]weights=new float[4];
        String[] names={"ravi","rakesh","rishabh"};

        ages[0]=34;
        ages[1]=14;
        ages[2]=23;

        weights[0]=45.9f;
        weights[1]=95.5f;
        weights[2]=75.8f;

        System.out.println(weights[0]);
        System.out.println(weights[1]);
        System.out.println(weights[2]);

        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);

        System.out.println(names[0]);
        System.out.println(names[1]);
        System.out.println(names[2]);
        System.out.println (names.length+" is length of array");
        System.out.println (weights.length+" is length of array");
        System.out.println (ages.length +" is length of array");

    }
}
public class basics {
    public static void main(String[] args) {
        _arraysexample obj=new _arraysexample();
       // obj.demoArrays();

      //  obj.multiArrays();
      //  obj.loop();
       // obj.greater();
        obj.position();

    }











}
