import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SzyfrujKwadratemTest {

    @Test
    void szyfrujKwadratem() {
    }

    @Test
    void szyfrujKwadratemtomi() {
        SzyfrujKwadratem tekst = new SzyfrujKwadratem("tomi");
        Assertions.assertEquals("tmoi",tekst.szyfrujKwadratem());
    }
    @Test
    void szyfrujKwadratemprogram() {
        SzyfrujKwadratem tekst = new SzyfrujKwadratem("program");
        Assertions.assertEquals("pgmrr_oa_",tekst.szyfrujKwadratem());
    }
    @Test
    void szyfrujKwadratemprogramista() {
        SzyfrujKwadratem tekst = new SzyfrujKwadratem("programista");
        Assertions.assertEquals("prs_rat_oma_gi__",tekst.szyfrujKwadratem());
    }
    @Test
    void szyfrujKwadratema() {
        SzyfrujKwadratem tekst = new SzyfrujKwadratem("a");
        Assertions.assertEquals("a",tekst.szyfrujKwadratem());
    }
    @Test
    void szyfrujKwadratemPustyString() {
        SzyfrujKwadratem tekst = new SzyfrujKwadratem("");
        Assertions.assertEquals("",tekst.szyfrujKwadratem());
    }
}