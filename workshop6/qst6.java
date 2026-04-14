package workshop6;

import java.util.Stack;

public class qst6 {
	public static void main(String[] args) {

        String sentence = "Hello World";
        String[] words = sentence.split(" ");

        Stack<String> stack = new Stack<>();

        for (String word : words) stack.push(word);

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop()).append(" ");
        }

        System.out.println(" After Reversed: " + result.toString().trim());
    }
}
