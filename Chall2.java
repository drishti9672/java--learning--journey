import java.util.Scanner;

public class Chall2 {
   public static void main(String[]args) {
       Scanner input=new Scanner(System.in);
       System.out.println("enter your first number:" );
       int a = input.nextInt();
       System.out.println("enter your second num");
       int b = input.nextInt();
       int c = a+b;
       int d = a-b;
       int e= a/b;
       int f = a%b;
       int g = a*b;

       System.out.println("the addition of your two numbers"+c);
       System.out.println("the subtraction of your two numbers"+d);

       System.out.println("the division of your two numbers"+e);
       System.out.println("the remainder 4"+f);
       System.out.println("the multiplication of your two numbers"+g);


   }
}
