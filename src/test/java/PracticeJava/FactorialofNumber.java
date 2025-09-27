package PracticeJava;

import java.util.Scanner;

public class FactorialofNumber {

    public static void main(String[] args){
      System.out.println("Enter the number to find it's factorial.");
        //Scanner fn = new Scanner(System.in);
        //int num = fn.nextInt();
        //int fact=1;

        //for(int i=2; i<=num; i++){
           // fact = fact*i;
       // }
       // System.out.println("The factorial of " + num + " is " + fact);

        int num = 8; int fact = 1;
        for(int i=1; i<=num; i++){

            fact = fact*i;
        }

        System.out.println("The factorial of " + num + " is " + fact);
        }

}
