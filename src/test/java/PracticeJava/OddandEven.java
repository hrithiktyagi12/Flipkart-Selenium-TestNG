package PracticeJava;

import java.util.Scanner;

public class OddandEven {

    public static void main(String[] args){
        Scanner oe = new Scanner(System.in);
        System.out.println("Print the Odd and Even!!");
        int num = oe.nextInt();

        if(num%2==0){
            System.out.println("Number is Even: "+num);
        }
        else {
            System.out.println("Number is Odd: "+num);
        }
    }
}
