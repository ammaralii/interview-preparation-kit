package hackerrank.search;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SwapNodesAlgoTest {
    @Test
    public void success_swapNodes_test_0() {
        List<List<Integer>> indexes = Arrays.asList(
                Arrays.asList(2, 3),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1)
        );
        List<Integer> queries = Arrays.asList(1, 1);

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(3, 1, 2),
                Arrays.asList(2, 1, 3)
        );

        assertEquals(expected, SwapNodesAlgo.swapNodes(indexes, queries));
    }

    @Test
    public void success_swapNodes_test_1() {
        List<List<Integer>> indexes = Arrays.asList(
                Arrays.asList(2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, -1),
                Arrays.asList(-1, 7),
                Arrays.asList(8, 9),
                Arrays.asList(10, 11),
                Arrays.asList(12, 13),
                Arrays.asList(-1, 14),
                Arrays.asList(-1, -1),
                Arrays.asList(15, -1),
                Arrays.asList(16, 17),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1)
        );
        List<Integer> queries = Arrays.asList(2, 3);

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(14, 8, 5, 9, 2, 4, 13, 7, 12, 1, 3, 10, 15, 6, 17, 11, 16),
                Arrays.asList(9, 5, 14, 8, 2, 13, 7, 12, 4, 1, 3, 17, 11, 16, 6, 10, 15)
        );

        assertEquals(expected, SwapNodesAlgo.swapNodes(indexes, queries));
    }

    @Test
    public void success_swapNodes_test_2() {
        List<List<Integer>> indexes = Arrays.asList(
                Arrays.asList(2, 3),
                Arrays.asList(4, -1),
                Arrays.asList(5, -1),
                Arrays.asList(6, -1),
                Arrays.asList(7, 8),
                Arrays.asList(-1, 9),
                Arrays.asList(-1, -1),
                Arrays.asList(10, 11),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1),
                Arrays.asList(-1, -1)
        );
        List<Integer> queries = Arrays.asList(2, 4);

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 9, 6, 4, 1, 3, 7, 5, 11, 8, 10),
                Arrays.asList(2, 6, 9, 4, 1, 3, 7, 5, 10, 8, 11)
        );

        assertEquals(expected, SwapNodesAlgo.swapNodes(indexes, queries));
    }
}
