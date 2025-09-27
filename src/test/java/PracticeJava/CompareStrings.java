package PracticeJava;

import java.util.Scanner;

public class CompareStrings {
    public static void main(String[] args){
        Scanner cs = new Scanner(System.in);
        System.out.println("Enter the First String!!");
        String s1 = cs.nextLine();
        System.out.println("Enter the Second String!!");
        String s2 = cs.nextLine();
        String result = s1.concat(s2);
        //String result = s1 + s2;
        System.out.println(result);

        if(s1.compareTo(s2) > 0){
            System.out.println("String s1 is greater than s2..");
        }
        else if (s1.compareTo(s2) < 0) {
            System.out.println("String s1 is smaller tha s2..");
        }
        else{
            System.out.println("Both are equal..");
        }
    }
}
