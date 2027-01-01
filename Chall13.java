import java.util.Scanner;

public class Chall13 {
    static void main() {
        //develop a program to print multiplication table for a given number
       /* using loop*/
        //using function
        multiplicationTable();


    }
    public static void multiplicationTable(){
        Scanner input = new Scanner (System.in);
        System.out.println("enter the number:");
        int num = input.nextInt();
        int i = 1;
        while(i<=10){
            System.out.println(num*i);
            i++;
        }
    }
}
