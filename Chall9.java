import java.util.Scanner;

public class Chall9 {
    static void main() {
        Scanner input =  new Scanner(System.in);
        System.out.println("enter a number:" );
        int num =  input.nextInt();
        if (num%2==0){
            System.out.println("the number is even");
        }else{
            System.out.println("your number is odd");
        }
    }
}
