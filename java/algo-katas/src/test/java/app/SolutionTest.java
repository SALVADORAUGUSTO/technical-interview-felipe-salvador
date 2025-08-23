package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SolutionTest {

    @Test
    void lookAndSay_basic() {
        var sol = new Solution();
        assertEquals("1", sol.lookAndSay(1));
        assertEquals("11", sol.lookAndSay(2));
        assertEquals("21", sol.lookAndSay(3));
        assertEquals("111221", sol.lookAndSay(5));
    }
}