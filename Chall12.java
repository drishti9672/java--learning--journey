import java.util.Scanner;

public class Chall12 {
    static void main() {
        // create a program that ca;culates grades based on marks
        Scanner input = new Scanner(System.in);
        System.out.println("enter your percentage:");
        float percent = input.nextFloat();
        if(percent>=90){
            System.out.println("you have got A grade");
        }else if (percent>=75){
            System.out.println("you have got B grade");
        }else if (percent>=60){
            System.out.println("you got C grade");
        }else if (percent>=30){
            System.out.println("you got D ");
        }else{
            System.out.println("you failed");
        }


    }




}
