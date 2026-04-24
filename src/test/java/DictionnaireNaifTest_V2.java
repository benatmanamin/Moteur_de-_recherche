import org.junit.Assert;
import org.junit.Test;

import inf353.DictionnaireNaif;

import static org.junit.Assert.*;

public class DictionnaireNaifTest_V2 {

    @Test
    public void indiceMotTest() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(6);
        dico.ajouterMot("machin");
        dico.ajouterMot("truc");
        dico.ajouterMot("muche");
        dico.ajouterMot("machine");
        dico.ajouterMot("enfant");
        dico.ajouterMot("et");

        Assert.assertEquals(dico.indiceMot("machin"), 0);
        Assert.assertEquals(dico.indiceMot("truc"), 1);
        Assert.assertEquals(dico.indiceMot("et"), 5);

        Assert.assertNotEquals(dico.indiceMot("truc"), 0);
        Assert.assertNotEquals(dico.indiceMot("muche"), 1);
        Assert.assertNotEquals(dico.indiceMot("machin"), 3);
        Assert.assertNotEquals(dico.indiceMot("et"), 6);
    }

    @Test
    public void motIndiceTest() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(6);
        dico.ajouterMot("machin");
        dico.ajouterMot("truc");
        dico.ajouterMot("muche");
        dico.ajouterMot("machine");
        dico.ajouterMot("enfant");
        dico.ajouterMot("et");

        Assert.assertEquals(dico.motIndice(0), "machin");
        Assert.assertEquals(dico.motIndice(1), "truc");
        Assert.assertEquals(dico.motIndice(3), "machine");
        Assert.assertEquals(dico.motIndice(5), "et");
        Assert.assertEquals(dico.motIndice(6), null);

        Assert.assertNotEquals(dico.motIndice(0), "truc");
        Assert.assertNotEquals(dico.motIndice(1), "muche");
        Assert.assertNotEquals(dico.motIndice(3), "machin");
        Assert.assertNotEquals(dico.motIndice(6), "e");
    }

    @Test
    public void contientTest() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(5);
        dico.ajouterMot("m");
        dico.ajouterMot("mo");
        dico.ajouterMot("mot");
        dico.ajouterMot("mots");
        dico.ajouterMot("mods");

        Assert.assertTrue(dico.contient("mot")); // Test du cas "de base"
        Assert.assertTrue(dico.contient("m")); // Test d'un mot à une lettre (faut-il tester le cas du mot vide ?)

        Assert.assertFalse(dico.contient("mod")); // Test d'une lettre manquante en fin de mot
        Assert.assertFalse(dico.contient("mds")); // Test d'une lettre manquante en milieu de mot
        Assert.assertFalse(dico.contient("ods")); // Test d'une lettre manquante en début de mot

        Assert.assertFalse(dico.contient("mott")); // Test d'une lettre en trop en fin de mot
        Assert.assertFalse(dico.contient("moot")); // Test d'une lettre en trop en milieu de mot
        Assert.assertFalse(dico.contient("mmot")); // Test d'une lettre en trop en début de mot
    }

    @Test
    public void contientPrefixeTestVrai() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(15);
        dico.ajouterMot("bold");
        dico.ajouterMot("agent");
        dico.ajouterMot("arrow");

        Assert.assertTrue(dico.contientPrefixe("bold"));
        Assert.assertTrue(dico.contientPrefixe("b"));
        Assert.assertTrue(dico.contientPrefixe("bo"));
        Assert.assertTrue(dico.contientPrefixe("arr"));
        Assert.assertTrue(dico.contientPrefixe("a"));
    }

    @Test
    public void contientPrefixeTestFaux() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(15);
        dico.ajouterMot("bold");
        dico.ajouterMot("agent");
        dico.ajouterMot("arrow");

        Assert.assertFalse(dico.contientPrefixe("bl"));
        Assert.assertFalse(dico.contientPrefixe("c"));
        Assert.assertFalse(dico.contientPrefixe("arrr"));
        Assert.assertFalse(dico.contientPrefixe("ow"));
    }

    @Test
    public void plusLongPrefixeDeTest() throws Exception {
        DictionnaireNaif dico = new DictionnaireNaif(11);
        dico.ajouterMot("argent");
        dico.ajouterMot("bal");
        dico.ajouterMot("ball");
        dico.ajouterMot("balle");
        dico.ajouterMot("pierre");
        dico.ajouterMot("grand");
        dico.ajouterMot("grandir");
        dico.ajouterMot("moulinet");
        dico.ajouterMot("moul");
        dico.ajouterMot("fil");
        dico.ajouterMot("fils");

        Assert.assertEquals(dico.plusLongPrefixeDe("argent"), "argent");
        Assert.assertEquals(dico.plusLongPrefixeDe("ballon"), "ball");
        Assert.assertEquals(dico.plusLongPrefixeDe("grandeur"), "grand");
        Assert.assertNotEquals(dico.plusLongPrefixeDe("pierr"), "pierre");
        Assert.assertNotEquals(dico.plusLongPrefixeDe("moulin"), "moulinet");
        Assert.assertNotEquals(dico.plusLongPrefixeDe("fils"), "fil");
    }

}
