package MODULE8;

public class FactorialRecursion {

        static int fact(int n) {
            if (n == 0 || n == 1)
                return 1;
            else
                return n * fact(n - 1);
        }

        public static void main(String args[]) {
            int num = 5;
            System.out.println("Factorial = " + fact(num));
        }
    }

