import java.util.HashSet;

public class FindDuplicate {
    public static void solve(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (set.contains(num)) {
                System.out.println(num + " is already duplicated");
            } else {
                set.add(num);
            }


        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 3, 6, 7, 15, 15, 4};
        FindDuplicate.solve(arr);
    }
}
