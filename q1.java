import java.util.Scanner;
import java.util.Stack;

public class q1 {
    // Function to reverse string using Stack
    public static String reverse(String s) {
        Stack<Character> stack = new Stack<>();

        // Saare characters stack mein push karo
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
        }

        // Stack se pop karke StringBuilder mein jodo
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String result = reverse(input);
        System.out.println("Reversed string: " + result);

        sc.close();
    }
}