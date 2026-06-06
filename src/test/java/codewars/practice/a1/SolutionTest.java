package codewars.practice.a1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class SolutionTest {
    @Test
    void addLettersTest() {
        assertEquals("z", Kata.addLetters());
        assertEquals("c", Kata.addLetters("a", "b"));
        assertEquals("f", Kata.addLetters("a", "b", "c"));
        assertEquals("a", Kata.addLetters("z", "a"));
        assertEquals("c", Kata.addLetters("z", "a", "b"));
    }
}
