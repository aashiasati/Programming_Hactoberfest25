// Hacktoberfest 2025 Contribution
// Author: Aashi Asati

public class AashiHacktoberfest25 {

    // Function to print greeting
    public static void greet() {
        System.out.println("Hello, Hacktoberfest 2025! 🎉");
        System.out.println("This is a contribution by Aashi Asati.");
    }

    // Function to calculate factorial
    public static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    // Function to check palindrome
    public static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equalsIgnoreCase(reversed);
    }

    // Function to print Fibonacci series
    public static void fibonacci(int terms) {
        int a = 0, b = 1;
        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= terms; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        // Greeting
        greet();

        // Factorial Example
        int num = 5;
        System.out.println("Factorial of " + num + " = " + factorial(num));

        // Palindrome Example
        String word = "madam";
        System.out.println(word + " is palindrome? " + isPalindrome(word));

        // Fibonacci Example
        fibonacci(7);
    }
}
