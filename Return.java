import java.util.Scanner;

public class Return {
    static void main() {
      // withot return statement




        //with return statement
        int a = readNumber()+2;
        int b = readNumber();
        System.out.println("the sum is "+(a+b));

/* in summary we can say
* we use reaturn statement when we want to get back a value
* like if we write here =  (int c = sum()  this will give us a error because sum is a void function)
* but if we write int d = readNumber()  it will return the value to where the functiomn is called)*/

// imp note-> the execution will be done till the return statement is written
        // like if it is written in between then the below function or statement written will not be executed
// return statement ends the function immediately


    }
    //without return statement
    public static void sum(){
        Scanner input = new Scanner (System.in);
        System.out.println("enter first number");
        int num1 = input.nextInt();
        System.out.println("enter your second number");
        int num2 = input.nextInt();
        System.out.println(num1+num2);

    }

    //with return statement
    public static int readNumber() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter first number");
        int num3 = input.nextInt();
        return num3;


    }
}
