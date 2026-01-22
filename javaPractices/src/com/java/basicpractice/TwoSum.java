package com.java.basicpractice;

import java.util.Arrays;

public class TwoSum {
    
public int[] twoSum(int[] numbers, int target) 
{ 
    int [] arr=new int[2];
    for(int i=0;i<numbers.length;i++)  // 0     4
    {
       for(int j=i+1;j<numbers.length;j++)  // -2  7  1   -1     1  3
       {
         if(numbers[i]+numbers[j]==target)
         {
             System.out.println(i+" "+j + " sjjjs");
             arr[0]=i+1;
             arr[1]=j+1;
                          
        return arr;            // System.out.println(Arrays.toString(arr));
         }
       }
    }
    return null; 
    }

public static void twosum(int arr[],int target)
{
    int i=0;
    int j = arr.length-1;
    int sum=0;

      while (i<j) 
        {
           sum =arr[i]+arr[j];
           if(sum ==target)
           {
                System.out.println((i+1)+"  "+ (j+1));
           }
           else if (target >sum)
           {
              i++;
           }
            else
            {
                j--;
            }  
        } 
    System.out.println("target is not matches");
}
    public static void main(String[] args) {
TwoSum t=new TwoSum();
   
    int [] arr={-2,7,-10,-1};
    int target=-3;

        System.out.println(Arrays.toString(t.twoSum(arr, target)));
        
    }
}