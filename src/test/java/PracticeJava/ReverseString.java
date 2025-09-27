package PracticeJava;

import java.util.Scanner;

public class ReverseString {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String.");
        String str = sc.next();
        String rev = "";
        String org_st = str;

        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
       if(org_st.equals(rev)){
           System.out.println("Palindrome: "+org_st);
       }
       else{
           System.out.println("Not Palindrome: "+org_st);
       }
    }

}
