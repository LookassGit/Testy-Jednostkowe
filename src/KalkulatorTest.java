import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void suma() {
        Assertions.assertEquals(5, Kalkulator.suma(2, 3));
    }

    @Test
    void testPodzielJezeliWynikCalkowity() {
        Assertions.assertEquals(3, Kalkulator.podziel(12, 4));
    }

    @Test
    void testPodzielJezeliWynikRzeczywisty() {
        Assertions.assertEquals(2.5, Kalkulator.podziel(10, 4));
    }

    //TDD

    @Test
    void testMetodyCzyPierwszaJezeliLiczbaAniPierwszaAniZlozona() {
        Assertions.assertFalse(Kalkulator.czyPierwsza(1));
    }

    @Test
    void testMetodyCzyPierwszaJezeliLiczbaPierwszaParzysta() {
        Assertions.assertTrue(Kalkulator.czyPierwsza(2));
    }

    @Test
    void testMetodyCzyPierwszaJezeliLiczbaPierwszaNieParzysta() {
        Assertions.assertTrue(Kalkulator.czyPierwsza(17));
    }

    @Test
    void testMetodyCzyPierwszaJezeliLiczbaZlozonaParzysta() {
        Assertions.assertFalse(Kalkulator.czyPierwsza(12));
    }

    @Test
    void testMetodyCzyPierwszaJezeliLiczbaZlozonaKwadratemLiczbyPierwszej() {
        Assertions.assertFalse(Kalkulator.czyPierwsza(25));
    }
}