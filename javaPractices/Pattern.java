package com.java.basicpractice.javaPractices;


public class Pattern {
    // Star Patterns 


    static void p1()  //square 
     {
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<5;j++)
            {
                System.out.print("*"+ " ");
                               
            }
            System.out.println();
        }
     }

     static void p2()//       |\
     {
        
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print("*"+" ");

            }
            System.out.println();
        }


     }

      static void p3() //    /|
      {
      
         for(int i=0;i<5;i++)
         {
            for (int j=i;j<5;j++)
            {
                System.out.print(" "+" ");
            }
            for(int k=0;k<=i;k++)
            { 
                System.out.print("*"+" ");
            }
            System.out.println();
         }



      }


    static void p4()//        |/
    {


           for(int i=0;i<5;i++)
           {

            for(int j=i;j<5;j++)
            {
              System.out.print("* ");

            }
            System.out.println();

           }


    }

       static void p5()   //   \|
       {
              
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print("  ");
            }
            for( int k=i;k<5;k++)
            {
                System.out.print("* " );
            }
            System.out.println();
        }
       }



       static void p6()   //   /|\
       {
            for (int i=0;i<5;i++)
            {

             for(int j=i;j<5;j++)
             {
                System.out.print(" ");
             }

              for(int k=0;k<=i;k++)
              {
                  System.out.print("*");
              }
                for(int l=0;l<i;l++)
                {
                    System.out.print("*");
                }
               System.out.println();
            }

       }


       static void p7()  //   \_/
         {

            for (int i=0;i<5;i++)
            {
                for(int j=0;j<=i;j++)
                {
                    System.out.print(" ");
                }
                for(int k=i;k<5;k++)
                {
                    System.out.print("*");
                }
                for(int l=i;l<4;l++)
                {
                    System.out.print("*");
                }
                System.out.println();
            }
          


         }
     public static void main(String[] args) {
        
       p1();

       System.out.println("=========================");

       p2();

              System.out.println("=========================");

              p3();
                     System.out.println("=========================");

                     p4();
                            System.out.println("=========================");

                            p5();
                                   System.out.println("=========================");

                                   p6();
                                          System.out.println("=========================");

                                          p7();

    }

}

