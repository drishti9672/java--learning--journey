import java.util.Scanner;

public class Chall4 {
   public static void main(String[]args) {

       //to make a code which will find perimeter of a rectangle
       System.out.println("welcome to perimeter calculating hub");
       Scanner input = new Scanner(System.in);
       System.out.print("enter first side of a rectangle:");
       float a = input.nextFloat();
       System.out.print("enter second side of a rectangle:");
       float b = input.nextFloat();
       System.out.print("enter third side of a rectangle:");
       float c = input.nextFloat();
       System.out.print("enter fourth side of a rectangle:");
       float d = input.nextFloat();
       float e = a+b+c+d;
       System.out.print("the perimeter of the rectangle is:"+e);


    }
}
