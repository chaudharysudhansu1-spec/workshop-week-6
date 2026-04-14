package workshop6;

import java.util.Arrays;
import java.util.Collections;

public class qst12 {
	public static void main(String[] args) {

        Integer[] nums = {5, 2, 8, 1, 9, 3};

        Arrays.sort(nums);
        System.out.println("Ascending: " + Arrays.toString(nums));

        Arrays.sort(nums, Collections.reverseOrder());
        System.out.println("Descending: " + Arrays.toString(nums));
    }
}
