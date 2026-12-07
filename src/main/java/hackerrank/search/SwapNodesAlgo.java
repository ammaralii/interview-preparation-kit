package hackerrank.search;

import java.util.ArrayList;
import java.util.List;

public class SwapNodesAlgo {

    /**
     * Complete the 'swapNodes' function below.
     * The function is expected to return a 2D_INTEGER_ARRAY.
     * The function accepts following parameters:
     * @param indexes 2D_INTEGER_ARRAY
     * @param queries INTEGER_ARRAY
     * @return 2D_INTEGER_ARRAY
     */
    public static List<List<Integer>> swapNodes(List<List<Integer>> indexes, List<Integer> queries) {
        int n = indexes.size();
        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Populate left and right child arrays (1-based indexing)
        for (int i = 0; i < n; i++) {
            left[i + 1] = indexes.get(i).get(0);
            right[i + 1] = indexes.get(i).get(1);
        }

        List<List<Integer>> result = new ArrayList<>();

        // Process each query
        for (int k : queries) {
            List<Integer> currentTraversal = new ArrayList<>();
            swapAndTraverse(1, 1, k, left, right, currentTraversal);
            result.add(currentTraversal);
        }

        return result;
    }

    private static void swapAndTraverse(int node, int depth, int k, int[] left, int[] right, List<Integer> traversal) {
        if (node == -1) {
            return;
        }

        // Swap children if current depth is a multiple of k
        if (depth % k == 0) {
            int temp = left[node];
            left[node] = right[node];
            right[node] = temp;
        }

        // Standard In-Order Traversal: Left -> Root -> Right
        swapAndTraverse(left[node], depth + 1, k, left, right, traversal);
        traversal.add(node);
        swapAndTraverse(right[node], depth + 1, k, left, right, traversal);
    }
}
