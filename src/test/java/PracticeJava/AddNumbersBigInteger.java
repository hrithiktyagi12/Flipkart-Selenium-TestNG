package PracticeJava;

import java.math.BigInteger;
import java.util.Scanner;

public class AddNumbersBigInteger {

    public static void main(String[] args){
        String num1 , num2;
        Scanner anb = new Scanner(System.in);
        System.out.println("Enter the first number.");
         num1 = anb.nextLine();
         System.out.println("Enter the second number.");
         num2 = anb.nextLine();

        BigInteger first = new BigInteger(num1);
        BigInteger second = new BigInteger(num2);
        BigInteger sum;

        sum = first.add(second);

        System.out.println("Sum of 2 numbers by using BigInteger is: "+sum);
    }
}
