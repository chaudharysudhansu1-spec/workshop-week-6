package workshop6;

import java.util.LinkedList;

public class qst2 {
	public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        System.out.println("Is empty? " + list.isEmpty());

        list.addFirst(15);
        list.addLast(10);
        list.addFirst(5);
        list.addLast(20);

        System.out.println("List: " + list);
        System.out.println("Is empty? " + list.isEmpty());
    }
}

