package app;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class SolutionTest {
    @Test
    void twoSum_basic() {
        var sol = new Solution();
        assertArrayEquals(new int[]{0,1}, sol.twoSum(new int[]{2,7,11,15}, 9));
    }


    @Test
    void twoSum_noAnswer() {
        var sol = new Solution();
        assertArrayEquals(new int[]{}, sol.twoSum(new int[]{1,2,3}, 7));
    }
}