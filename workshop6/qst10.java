package workshop6;

import java.util.HashMap;

public class qst10 {
	public static void main(String[] args) {

        HashMap<String, String> contacts = new HashMap<>();

        contacts.put("Sudhamshu", "9819076984");
        contacts.put("rijan",   "9816365668");
        contacts.put("Jerry", "9810056899");

        for (String name : contacts.keySet()) {
            System.out.println(name + " → " + contacts.get(name));
        }
    }
}

