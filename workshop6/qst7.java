package workshop6;

import java.util.ArrayDeque;

public class qst7 {
	public static void main(String[] args) {

        ArrayDeque<String> queue = new ArrayDeque<>();

        queue.add("Document1");
        queue.add("Document2");
        queue.add("Document3");
        
        System.out.println("Printed: " + queue.poll());

        queue.add("Document4");
        queue.add("Document5");

        System.out.println("Next job: " + queue.peek());

        System.out.println("Queue: " + queue);
    }
}

