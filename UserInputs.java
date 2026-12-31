import java.util.Scanner;

public class UserInputs {
    public static class UserInput {
        public static void main(String[] args ) {
            Scanner input = new Scanner(System.in);
            System.out.print("please enter your name:");
            String name = input.nextLine();
            System.out.println("good morning"+name);

            System.out.println(name +  " also tell me your age");
            int age = input.nextInt();
            System.out.println("your age is:"+age);


            // ecplicit and implicit type conversions
            float my_num= 10; // int can be remain in float type  this is implicit type conv
             int num2= (int) 2.45d; // explixt type conv.

            System.out.println(num2); // output will be 2 only as we convert double to int explicitly
             // explixit also called narrowing or casting
            //implicit also called coercion
        }
    }

    public static class ConditionalStat {
    }
}
