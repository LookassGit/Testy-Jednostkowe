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
    void testSzyfrujCezarem2KluczWiekszyNizDlugosc() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem2("abc", 29));
    }

    @Test
    void testSzyfrujCezarem2Spacja() {
        Assertions.assertEquals("cd ef", Szyfr.szyfrujCezarem2("ab cd", 2));
    }

    @Test
    void testSzyfrujCezarem2Pusty() {
        Assertions.assertEquals("", Szyfr.szyfrujCezarem2("", 234));
    }

    @Test
    void testSzyfrujCezarem2Podstawowe() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem2("abc", 3));
    }

    @Test
    void testSzyfrujCezarem2Zawijanie() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem2("xyz", 3));
    }

    @Test
    void testOdszyfrujCezarem2() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem2("def", -3));
    }
}