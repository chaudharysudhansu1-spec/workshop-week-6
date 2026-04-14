package workshop6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class qst3 {
	 public static void main(String[] args) {

	        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
	        int positions = 2;

	        System.out.println("Before: " + list);

	        Collections.rotate(list, positions);

	        System.out.println("After rotating right by " + positions + ": " + list);
	    }
	}

