import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {
    @Test
    void testSzyfrujCezaremPusty() {
        Assertions.assertEquals("", Szyfr.szyfrujCezarem("", 234));
    }

    @Test
    void testSzyfrujCezaremPodstawowe() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 3));
    }

    @Test
    void testSzyfrujCezaremZawijanie() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("xyz", 3));
    }

    @Test
    void testOdszyfrujCezarem() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("def", -3));
    }

    @Test
    void testSzyfrujCezaremKluczWiekszyNizDlugosc() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 29));
    }

    @Test
    void testSzyfrujCezaremSpacja() {
        Assertions.assertEquals("cd ef", Szyfr.szyfrujCezarem("ab cd", 2));
    }
}