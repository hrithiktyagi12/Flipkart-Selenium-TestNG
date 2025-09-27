package PracticeJava;

public class FibonacciSeries {

    public static void main(String[] args){
        int a = 0, b = 1;
        int num = 10;
        System.out.print("Fibonacci series is: " + a + "," + b);
        for(int i=2; i<num; i++){
            int value = a + b;
            System.out.print("," + value);
            a = b;
            b = value;
        }
    }
}
