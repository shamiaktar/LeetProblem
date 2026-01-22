package com.java.basicpractice;

import java.util.Arrays;
import java.util.Scanner;

public class Guvi1 extends OddOrEven{
    

    public static boolean beautiful(int arr[])
    {
        int sum=0;

        for (int i : arr) {
               sum+=i;    
        }
        System.out.println(sum);
        if(sum%2==0 && sum%3==0 && sum%5==0)
        {

        
            return true;5
        }
        else 
        {
            return false;
            
        }
            

    }



    public static void main(String[] args) {
        
       Scanner in = new Scanner(System.in);
       System.out.println("enter te number of array");

       int size=in.nextInt();
 
        int arr[]= new int[size];
      for(int i=1;i<=size;i++)
        {

            System.out.println("enter the "+i+" "+"element of array");
            int e=in.nextInt();
            arr[i-1]=e;

        }

        System.out.println(Arrays.toString(arr));
        System.out.println(beautiful(arr));

in.close();


if(Guvi1.oddeven(10))
{
    System.out.println("the giver Array is beautiful");
}
else{
    System.out.println("the given array is not beautiful");
}

    }
}
