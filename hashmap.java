import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class hashmap {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        // adding values to hashmap
        map.put("subir", 23);
        map.put("tuhin", 23);
        map.put("avishikata", 22);
        map.put("Sayani", 21);
        System.out.println(map);

        // updating a exsiting key value
        map.put("Sayani", 22);
        System.out.println(map);

        // search for a exsiting key
        if (map.containsKey("Sayani")) {
            System.out.println("key is present");
        } else {
            System.out.println("key does not exist");
        }

        // get value of existing key
        System.out.println(map.get("Sayani"));
        System.out.println(map.get("ramit"));

        // itereation is map using for each loop
        // befor that use of for each loop
        int arr[] = { 1, 2, 6, 3, 4, 5 };
        for (int val : arr) {
            System.out.print(val + " ");

        }
        System.out.println();

        // using this principle we will iterate to the map
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey());
            System.out.println(e.getValue());

        }

        // using iterator
        // Iterator i=map.entrySet().iterator();
        // for()

        // iterate by pulling the key
        Set<String> key = map.keySet();
        for (String k : key) {
            System.out.println(k + " " + map.get(k));
        }

    }

}
