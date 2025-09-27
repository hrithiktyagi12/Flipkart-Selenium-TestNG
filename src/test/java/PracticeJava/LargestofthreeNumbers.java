package PracticeJava;

import java.util.Scanner;

public class LargestofthreeNumbers {

    public static void main(String[] args){

        Scanner ln = new Scanner(System.in);
        System.out.println("Print the largest of 3 numbers.");
        int num1 = ln.nextInt();
        int num2 = ln.nextInt();
        int num3 = ln.nextInt();

        if(num1>num2 && num1>num3){
            System.out.println("Num1 is greater: "+num1);
        }
        else if (num2 > num1 && num2 > num3) {
            System.out.println("Num2 is greater: "+num2);
        }
        else if (num3 > num1  && num3>num2) {
            System.out.println("Num3 is greater: "+num3);
        }
        else {
            System.out.println("Invalid");
        }
    }
}
