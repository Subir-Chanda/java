import java.util.HashMap;
import java.util.Map;

public class Find_Missing_and_Repeated_Values {
    public int[] find(int[][] grid) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans[] = new int[2];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (map.containsKey(grid[i][j])) {

                    map.put(grid[i][j], 2);
                } else {
                    map.put(grid[i][j], 1);
                }
            }
        }
        for (int i = 1; i <= grid.length * grid[0].length; i++) {
            if (!map.containsKey(i)) {
                ans[1] = i;
                continue;
            }
            if (map.get(i) > 1) {
                ans[0] = i;
            }

        }

        return ans;
    }

    public static void main(String[] args) {
        int grid[][] = { { 1, 2, 5 }, { 3, 6, 9 }, { 7, 8, 9 }, { 10, 11, 12 } };
        Find_Missing_and_Repeated_Values sol = new Find_Missing_and_Repeated_Values();
        System.out.println(sol.find(grid)[0] + " " + sol.find(grid)[1]);

    }

}
