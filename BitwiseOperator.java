public class BitwiseOperator {
    static void main() {
        // Bitwise Operators
        //1) AND(&) operator = gives 1 when both are one (in bitwise number system)
        System.out.println(12&13);

        //2) OR(|) operator= gives 1 if any one is one(in bitwise number system)
        System.out.println(12|14);

        //3) XOR(^) operator = each bit of the output is 1 if the coressponding bits  of operands are different
        System.out.println(12^19);

        //NOT/compliment(~) operator= inverts bits of the operand(operator used on only one operand
        System.out.println(~12);

        //LEFT SHIFT(<<) operator= adds a zero on right and removes the leftmost bit(the operand will be multiplied by 2 raise to the power no of shift
        System.out.println(12<<2);

        //RIGHT SHIFT(>>) operator= adds a 0 or 1 to leftmost bit if bit is pos ot neg respectively(divides the operand by 2 raise to power no of shifts
        System.out.println(12>>1);
    }
}
