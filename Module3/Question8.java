package Module3;

public class Question8 {

        public static void main(String[] args) {
            int result1 = 10 + 5 * 2;      // Multiplication happens before addition
            int result2 = (10 + 5) * 2;    // Parentheses change the order
            int result3 = 20 / 5 + 3 * 2;  // Division, then multiplication, then addition
            int result4 = 15 - 3 + 2;      // Left to right for same-precedence operators

            System.out.println("10 + 5 * 2 = " + result1);
            System.out.println("(10 + 5) * 2 = " + result2);
            System.out.println("20 / 5 + 3 * 2 = " + result3);
            System.out.println("15 - 3 + 2 = " + result4);
        }


}
