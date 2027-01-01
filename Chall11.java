import java.util.Scanner;

public class Chall11 {
    static void main() {
        //create a program to check if a given year is a leap year
        Scanner input = new Scanner(System.in);
        System.out.println("enter your year:");
        int year = input.nextInt();
        if (year%400==0){
            System.out.println("the year is a leap year");
        }else if (year%4==0 && year%100 !=0){
            System.out.println("the given year is a leap year");
        }else{
            System.out.println("this is not a leap year ");
        }


        //or we can make it more smaller code
        System.out.println("enter your year:");
        int year1 = input.nextInt();
        if (year1%400==0 || (year%4==0 && year%100 !=0)){
            System.out.println("this year is a leap year");
        } else{
            System.out.println("this year is not a leap year");
        }

    }
}
