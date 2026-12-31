public class Operators {
    static void main() {
        //assignment operator
        int myInt = 52;
        System.out.println(myInt);
        int newInt = myInt;
        System.out.println(newInt);

    // OPERATOR ASSOCIATIVITY= which operator will be evaluated firs
        // OPERATOR PRECEDENCE = if there are same operator many times then the direction will be told by this
        System.out.println(5/5*9+6-23); // associativity
        System.out.println(25/5/5); // precedence

        //SHORTHAND OPERATORS
        int a=4;
        a+=5;
        System.out.println(a);
        a/=9;
        System.out.println(a);


     //UNARY OPERATORS
     int b= 5;
     int c=-b;
        System.out.println(c + " and" +b);

        //pre increment/decrement= increases/decreses value by one firstly then use4s it
        //post increment/decrement= increases/decreases the value after using

        int num1 = 2;
        num1++;
        System.out.println(num1);

        System.out.println(num1++);
        System.out.println(num1);
        System.out.println(--num1);


        //Relational Operaators
        System.out.println(5>=6);
        System.out.println(true==true);
        System.out.println(5!=5);



    }
}
