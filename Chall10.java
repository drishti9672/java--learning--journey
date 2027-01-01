import java.util.Scanner;

public class Chall10 {
    static void main() {
        // create a program to determine the greatest of three numbers
        Scanner input = new Scanner(System.in);
        System.out.println("enter your first number:");
        int a = input.nextInt();
        System.out.println("enter your second number:");
        int b = input.nextInt();
        System.out.println("enter your third number:");
        int c = input.nextInt();
        if(a>=b&& a>=c){
            System.out.println(" first number is the greatest");
        }else if (b>=c){
            System.out.println("second number is greatest");
        }else{
            System.out.println("third number is greatest");
        }





    }
}
