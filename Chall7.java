import java.util.Scanner;

public class Chall7 {
    static void main() {
        // create a program to calculate simple interest
       Scanner input = new Scanner(System.in);
        System.out.println("tell principle:");
        float a = input.nextFloat();
        System.out.println("enter time:" );
        float b = input.nextFloat();
        System.out.println("enter ratee in numbers:");
        float c = input.nextFloat();
        System.out.println("the simple interest is " +(a*b*c)/100);



    }
}
