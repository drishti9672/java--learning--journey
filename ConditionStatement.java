import java.util.Scanner;

public class ConditionStatement {
    static void main() {
        boolean ismale = true;
        String name = "rahul";
        if (ismale){
            System.out.println("Mr." + name);
        } else{
            System.out.println("Ms."+ name);
        } //curly braces can be ommitted if there is single line statement


        boolean isSeniorCitizen= false;
        boolean isAdult= false;

        if (isSeniorCitizen){
            System.out.println("hello senior citizen");
        } else if(isAdult){
                System.out.println("hello adult");
            }else{
                System.out.println("hello child");
            }//if else ladder


        //using relational operator
        Scanner input = new Scanner(System.in);
        System.out.println("enter your age:");
        int age = input.nextInt();

        if (age>=18){
            System.out.println("ypu can drive");
        } else{
            System.out.println("you cant drive");
        }

        //using logical operators = when the result is affected by or decided by multiple factors
        System.out.println("are you a female: (True / False)");
        boolean isFemale = input.nextBoolean();

        if (age<5){
            System.out.println("you got 75% discount");
        }else if (isFemale){
            System.out.println("you got 50% discount");
        } else if (age>=60 && !isFemale){
            System.out.println("you got 25% discount");
        } else{
            System.out.println("you got no discount");
        }
        }
    }



