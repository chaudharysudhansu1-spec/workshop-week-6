package workshop6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class qst14 {
	public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(10, 25, 33, 47, 56, 72, 89)
        );
        
        Collections.sort(list);

        int target = 47;
        int index = Collections.binarySearch(list, target);

        if (index >= 0)
            System.out.println(target + " found at index: " + index);
        else
            System.out.println(target + " not found");
    }

}
