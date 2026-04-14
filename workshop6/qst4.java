package workshop6;

import java.util.Collections;
import java.util.LinkedList;

public class qst4 {
	public static void main(String[] args) {

        LinkedList<String> colors = new LinkedList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Pink");

        System.out.println("All colors:");
        for (String c : colors) System.out.println(c);

        System.out.println("Contains Red? " + colors.contains("Red"));

        Collections.shuffle(colors);
        System.out.println("Shuffled: " + colors);

        Collections.sort(colors);
        System.out.println("Sorted: " + colors);
    }
}
