package PracticeJava;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args){
        Scanner rn = new Scanner(System.in);
        System.out.println("Print reverse of number.");
        int num = rn.nextInt();
        int rev = 0;

        while(num>0){
            rev = rev*10 + num%10;
            num = num/10;
        }
        System.out.println("Reverse of number is: " +rev);
    }
}
