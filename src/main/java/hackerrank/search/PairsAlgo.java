package hackerrank.search;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PairsAlgo {
    public static int pairs(int k, List<Integer> arr) {
        Set<Integer> numbers = new HashSet<>(arr);
        int count = 0;

        for (int num : arr) {
            if (numbers.contains(num - k)) {
                count++;
            }
        }

        return count;
    }
}
