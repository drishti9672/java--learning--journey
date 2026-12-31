public class FunctionsOrMethods {
    static void main() {
        // functions = block of reusable code
        System.out.println("we are calling greeting function");
        greeting();
        pattern();

    }


    public static void greeting(){
        System.out.println("good morning");
    }
    public static void pattern() {
        int a = 5;
        int i = 0;
        while (i <= a) {
            System.out.print("*");

            int b = 0;
            while (b < i) {
                System.out.print(" *");
                b++;
            }
            System.out.println(" ");
            i++;
        }
    }
}
