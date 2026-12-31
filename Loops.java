import java.util.Scanner;

public class Loops {
    static void main() {
        //while loop = iterates over a condition
        int a = 1; // initialisation
        while(a<=10){  // condition
            System.out.println(a);  // actual work
            a+=1;   // updating the condition
        }

        int b = 200;
        while(b>=1){
            System.out.println(b);
            b-=1;
        }

        // take input from user and print nos till that number
        Scanner input =  new Scanner(System.in);
        System.out.println("enter your number:" );
        int num = input.nextInt();
        int count=1;
        while(count<=num){
            System.out.println(count);
            count+=2;
        }

        // take input from user until a specific number
        int i = 1;
        while(i<5){
            System.out.print("enter a number:");
            int c = input.nextInt();
            System.out.println("your number is "+ c);
            ++i;
        }

    }
}
