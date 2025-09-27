package PracticeJava;

import java.util.Scanner;

public class Whileloop {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            while (true) {
                System.out.println("Input an integer");
                int n = input.nextInt();
                if (n != 0) {
                    System.out.println("You entered " + n);
                    continue;
                }
                else {
                    break;
                }
            }
        }
}
