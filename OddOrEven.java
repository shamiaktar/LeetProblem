package com.java.basicpractice;

import java.util.Scanner;

public class OddOrEven {
    
         public static boolean oddeven(int n)
         {

            if(n%2==0)
            {
                return true;
            }
           else
           {
            return false;
           }

            
         }




    public static void main(String[] args) {
    
       Scanner inp =new Scanner(System.in);
        
       System.out.println("enter the number to check Even or Odd");

       int n=inp.nextInt();
       if(OddOrEven.oddeven(n))
       {
         System.out.println("the given number is even"+ " "+ n);

       }
       else{
        System.out.println("the given number is odd"+ "  "+n);
       }


  inp.close();

       
    }
}
