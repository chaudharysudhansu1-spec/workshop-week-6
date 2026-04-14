package workshop6;

import java.util.TreeSet;

public class qst8 {
	public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();

        names.add("Zara");
        names.add("Alice");
        names.add("Mona");
        names.add("Alice"); 
        names.add("Bob");

        System.out.println("Names(sorted): " + names);
    }
}

