package workshop6;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class qst9 {
	static Set<String> performUnion(Set<String> a, Set<String> b) {
        Set<String> union = new HashSet<>(a);
        union.addAll(b);   
        return union;
    }

    static Set<String> performIntersection(Set<String> a, Set<String> b) {
        Set<String> inter = new HashSet<>(a);
        inter.retainAll(b);  
        return inter;
    }

    static Set<String> performDifference(Set<String> a, Set<String> b) {
        Set<String> diff = new HashSet<>(a);
        diff.removeAll(b);   
        return diff;
    }

    public static void main(String[] args) {
        Set<String> set1 = new HashSet<>(Arrays.asList("Dog","Cat","Elephant","Lion"));
        Set<String> set2 = new HashSet<>(Arrays.asList("Cat","Giraffe","Dog","Monkey"));

        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);
        System.out.println("Union: " + performUnion(set1, set2));
        System.out.println("Intersection: " + performIntersection(set1, set2));
        System.out.println("Difference: " + performDifference(set1, set2));
    }
}
