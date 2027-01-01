import java.util.Scanner;

public class Chall8 {
    static void main() {
        // create a program that determines if a number is pos, neg, or zero
        Scanner input =  new Scanner(System.in);
        System.out.println("enter any number:");
        int num = input.nextInt();
        if (num>0){
            System.out.println("your number is positive");
        }else if(num<0){
            System.out.println("your number is negative");
        }else{
            System.out.println("your number is zero");
        }
    }
}
