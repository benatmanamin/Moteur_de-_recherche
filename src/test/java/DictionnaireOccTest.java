import org.junit.Assert;
import org.junit.Test;

import inf353.DictionnaireOcc;

import static org.junit.Assert.*;

public class DictionnaireOccTest { // Faire en sorte que nbOcc renvoie 0 si le mot n'est pas présent

	@Test
	public void dicoOccTest() throws Exception {
		DictionnaireOcc dico = new DictionnaireOcc(10);
		dico.ajouterMot("machin");
		dico.ajouterMot("truc");
		dico.ajouterMot("muche");
		dico.ajouterMot("machine");
		dico.ajouterMot("enfant");
		dico.ajouterMot("et");
		dico.ajouterMot("et");
		dico.ajouterMot("trucs");
		dico.ajouterMot("muche");

		Assert.assertEquals(dico.nbOcc("machin"), 1);
		Assert.assertEquals(dico.nbOcc("truc"), 1);
		Assert.assertEquals(dico.nbOcc("muche"), 2);
	}
}
