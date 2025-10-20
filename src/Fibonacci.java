import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {

        int num , numA=0, numB=1, numC=0;
        Scanner input = new Scanner(System.in);

       num=7;
       for (num=num; num<100; num=num+7)
       {
           System.out.println(num);
       }




    }

    public  static  void msg(int Value)
    {
        System.out.print(Value+",");
    }

    public  static  void fibonacci(int numA, int numB, int numC, int num)
    {
        msg(numA);
        msg(numB);
        for (int i=1; i<=num; i++)
        {
            numC=numA+numB;
            msg(numC);
            numA=numB;
            numB=numC;
        }
    }



}
