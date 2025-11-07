import java.util.ArrayList;
import java.util.Collections;

public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // creating a arraylist by adding element at end of list
        list.add(1);
        list.add(10);
        list.add(5);
        list.add(4);
        System.out.println(list);

        // get element from the list
        int a = list.get(2);
        System.out.println(list);
        System.out.println(a);

        // add element between the list
        list.add(2, 5);
        System.out.println(list);

        // update a element of the list
        list.set(0, 9);
        System.out.println(list);

        // delete element from the list
        list.remove(4);
        System.out.println(list);

        // SIZE OF LIST
        System.out.println(list.size());

        // print the whole arraylist by indexing method
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // sort the arraylist
        Collections.sort(list);
        System.out.println(list);
    }

}
