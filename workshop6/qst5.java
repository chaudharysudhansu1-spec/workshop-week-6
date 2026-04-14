package workshop6;

import java.util.Stack;

public class qst5 {
	 public static void main(String[] args) {

	        Stack<String> tasks = new Stack<>();

	        tasks.push("Read");
	        tasks.push("Write");
	        tasks.push("Code");

	        System.out.println("Popped: " + tasks.pop());

	        tasks.push("Debug");
	        tasks.push("Test");

	        System.out.println("Top task: " + tasks.peek());

	        System.out.println("Stack: " + tasks);
	    }
	}

