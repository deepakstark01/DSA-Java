import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] diwali) {
        int[] array = new int[10];
        int num ;
        Scanner input = new Scanner(System.in);
        System.out.println("ENter the number in array inside at index\n");
        for (int i = 0; i <array.length ; i++) {
            System.out.print("Enter value at index "+i+": ");
            array[i]=input.nextInt();
        }

        System.out.println("Your created array is : ");
        for (int i = 0; i <array.length ; i++) {
            System.out.print(array[i]+"  ");

        }

        System.out.println("\nFind the number you want enter the value : ");

        num = input.nextInt();

        // binary search
        int ValueFound = binary_search(array,num);
        if(ValueFound>=0)
        {
            System.out.println("Congratulations You got the num "+ num+" At the index "+ ValueFound);
        }
        else
        {
            System.out.println("Sorry  You got the wrong  num "+ num+" not found index ");

        }


    }

     public  static  int binary_search(int[] arr,int num)
     {
         int low , high , mid;
         low = 0;
         high=arr.length-1;


         while (low<=high)
         {
             mid = (low+high)/2;

             if(arr[mid]==num)
             {
                 return mid;
             } else if (arr[mid]>low) {
                 low=mid+1;
             }
             else
             {
                 high=mid-1;
             }
         }

         return -1;
     }

}
