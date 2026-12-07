package hackerrank.search;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;

public class PairsAlgoTest {
    @Test
    public void success_pairs_test_0() {
        // Sample Input: n = 5, k = 2, arr = [1, 5, 3, 4, 2]
        assertEquals(3, PairsAlgo.pairs(2, Arrays.asList(1, 5, 3, 4, 2)));
    }

    @Test
    public void success_pairs_test_1() {
        // Sample Input: n = 10, k = 1, arr = [363374326, 364147530, 61825163, 1073065718, 1281246024, 1399469912, 428047635, 491595254, 879792181, 1069262793]
        assertEquals(0, PairsAlgo.pairs(1, Arrays.asList(363374326, 364147530, 61825163, 1073065718, 1281246024, 1399469912, 428047635, 491595254, 879792181, 1069262793)));
    }

    @Test
    public void success_pairs_test_2() {
        // Sample Input: n = 7, k = 2, arr = [1,3,5,8,6,4,2]
        assertEquals(5, PairsAlgo.pairs(1, Arrays.asList(1, 3, 5, 8, 6, 4, 2)));
    }

    @Test
    public void success_pairs_test_3() {
        // Prompt Example: k = 1, arr = [1, 2, 3, 4] -> pairs: [2,1], [3,2], [4,3]
        assertEquals(3, PairsAlgo.pairs(1, Arrays.asList(1, 2, 3, 4)));
    }

    @Test
    public void success_pairs_test_4() {
        // No matching pairs
        assertEquals(0, PairsAlgo.pairs(10, Arrays.asList(1, 3, 6, 12)));
    }

    @Test
    public void success_pairs_test_5() {
        // Max constraint boundary check (avoids int overflow)
        assertEquals(1, PairsAlgo.pairs(1000000000, Arrays.asList(2147483647, 1147483647)));
    }
}
