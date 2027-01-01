import java.util.Scanner;

public class Chall6 {
    public static void main(String[]args) {
        System.out.println("this is area calculating site of a triangle");
        Scanner input  = new Scanner(System.in);
        System.out.print("enter height of triangle:");
        float  a = input.nextFloat();

        System.out.print("enter base of triangle:");
        float  b = input.nextFloat();
        double c = (1.0/2.0)*a*b;
        System.out.println("the area of the triangle is :"+c);




    }
}
