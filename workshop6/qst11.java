package workshop6;

import java.util.HashMap;
import java.util.Map.Entry;

public class qst11 {
	static void printMap(HashMap<String, String> map) {
        for (Entry<String, String> entry : map.entrySet())
            System.out.println(entry.getKey() + " → " + entry.getValue());
    }

    static String getCapital(HashMap<String, String> map, String country) {
        return map.getOrDefault(country, "Not found");
    }

    static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }

    public static void main(String[] args) {
        HashMap<String, String> cc = new HashMap<>();
        cc.put("Nepal",   "Kathmandu");
        cc.put("India",   "New Delhi");
        cc.put("France",  "Paris");
        cc.put("Japan",   "Tokyo");
        cc.put("Brazil",  "Brasilia");

        printMap(cc);
        System.out.println("Capital of Nepal: " + getCapital(cc, "Nepal"));
        System.out.println("Has Paris? " + containsCapital(cc, "Paris"));
    }
}
