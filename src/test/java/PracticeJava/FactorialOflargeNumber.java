package PracticeJava;

import java.math.BigInteger;
import java.util.Scanner;

public class FactorialOflargeNumber {

    public static void main(String[] args){
        Scanner ln = new Scanner(System.in);
        System.out.println("Print the Factorial of large number!");
        int num = ln.nextInt();

        BigInteger fact = new BigInteger("1");
        BigInteger facts = new BigInteger("1");

        for(int i=2; i<=num; i++){
            fact = fact.multiply(facts);
            facts = facts.add(BigInteger.ONE);
        }

        System.out.println("The factorial of big number " + num + "  is " + fact);

    }
}
