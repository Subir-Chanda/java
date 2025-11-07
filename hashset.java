import java.util.HashSet;
import java.util.Iterator;

public class hashset {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        // hashset only have unique values.no duplicate values can be present in Hashset
        // adding element to the hash set
        set.add(1);
        set.add(4);
        set.add(3);
        set.add(5);
        System.out.println(set);
        // set elemtns can be arranged in any order.does not depent on input order

        // serch for a element
        if (set.contains(3)) {
            System.out.println("yes");
        }

        // delete element from set
        set.remove(5);
        System.out.println(set);

        // size of set
        System.out.println(set.size());

        // iteration in set
        Iterator it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");

        }

        // empty conditn
        if (set.isEmpty()) {
            System.out.println("set is empty");
        } else {
            System.out.println("set is not empty");
        }
    }

}
