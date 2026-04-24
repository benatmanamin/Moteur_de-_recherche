import org.junit.Test;

import inf353.DictionnaireNaif;

import static org.junit.Assert.*;

public class DictionnaireNaifTest {

    @Test
    public void contientPrefixeTestVrai() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(15);
        dico.ajouterMot("bold");
        dico.ajouterMot("agent");
        dico.ajouterMot("arrow");

        assertTrue(dico.contientPrefixe("bold"));
        assertTrue(dico.contientPrefixe("b"));
        assertTrue(dico.contientPrefixe("bo"));
        assertTrue(dico.contientPrefixe("arr"));
        assertTrue(dico.contientPrefixe("a"));
    }

    @Test
    public void contientPrefixeTestFaux() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(15);
        dico.ajouterMot("bold");
        dico.ajouterMot("agent");
        dico.ajouterMot("arrow");

        assertFalse(dico.contientPrefixe("bl"));
        assertFalse(dico.contientPrefixe("c"));
        assertFalse(dico.contientPrefixe("arrr"));
        assertFalse(dico.contientPrefixe("ow"));
    }

    @Test
    public void contientTestFaux() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(15);
        dico.ajouterMot("bold");
        dico.ajouterMot("agent");
        dico.ajouterMot("arrow");
        dico.ajouterMot("Mot");
        dico.ajouterMot("mot");
        dico.ajouterMot("MOTTT");

        assertFalse(dico.contient("b"));
        assertFalse(dico.contient("agen"));
        assertFalse(dico.contient("MOTTt"));
        assertFalse(dico.contient("arro"));
        assertFalse(dico.contient("mott"));
    }

    @Test
    public void contientTestVrai() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(15);
        dico.ajouterMot("bold");
        dico.ajouterMot("agent");
        dico.ajouterMot("arrow");
        dico.ajouterMot("Mot");
        dico.ajouterMot("MOTTT");
        dico.ajouterMot("mot");

        assertTrue(dico.contient("bold"));
        assertTrue(dico.contient("agent"));
        assertTrue(dico.contient("MOTTT"));
        assertTrue(dico.contient("arrow"));
        assertTrue(dico.contient("mot"));
    }

    // @Test
    // public void indiceMotTestVrai() throws Exception{
    // int N = 50;
    // DictionnaireNaif dico = new DictionnaireNaif(N);
    // String s = "";
    // for(int i = 0; i < N; i++){
    // s+="a";
    // }
    //
    // assertEquals(dico.indiceMot(s), N - 1);
    // }
}
