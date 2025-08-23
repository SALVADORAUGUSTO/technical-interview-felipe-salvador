package app;


import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;


public class Solution {

    public String lookAndSay(int input) {
        AtomicReference<String> last = new AtomicReference<>("1");
        IntStream.range(1, input).forEach(i -> {
            String actual = last.get();
            StringBuilder next = new StringBuilder();
            int count = 1;
            for (int index = 1; index <= actual.length(); index++) {
                if (index < actual.length() &&
                        actual.charAt(index) == actual.charAt(index - 1)) {
                    count++;
                } else {
                    next.append(count).append(actual.charAt(index-1));
                    count = 1;
                }
            }
            last.set(next.toString());
        });

        return last.get();
    }
}