package PracticeJava;

import java.util.Scanner;

public class NestedIfElseClause {

    public static void main(String[] args){
        int marksObtain, passingMarks;
        char grade;

        passingMarks = 50;

        Scanner ns = new Scanner(System.in);
        System.out.println("Marks obtain by you!!");

        marksObtain = ns.nextInt();

        if(marksObtain >= passingMarks){
           if(marksObtain > 95){
               grade = 'A';
               System.out.println(grade);
           }
           else if (marksObtain > 85){
               grade = 'B';
               System.out.println(grade);
           }
           else if (marksObtain > 75){
               grade = 'C';
               System.out.println(grade);
           }
           else if (marksObtain > 65){
               grade = 'D';
               System.out.println(grade);
           }
           }
           else{
               grade = 'E';
               System.out.println("You Failed the exam your grade is: "+grade);
           }
        }
    }

