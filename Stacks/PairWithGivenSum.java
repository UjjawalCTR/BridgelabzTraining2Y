import java.util.HashSet;
import java.util.Set;

public class PairWithGivenSum {
    public static boolean hasPairWithSum(int[] arr, int target) {
        Set<Integer> visited = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (visited.contains(complement)) {
                System.out.println("Pair found: (" + complement + ", " + num + ")");
                return true;
            }
            visited.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 2, 5, 3, 1};
        int target = 10;
        if (!hasPairWithSum(arr, target)) {
            System.out.println("No pair found.");
        }
    }
}
