/* import java.io.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import inf353.RepresentationRequete;

public class RepresentationRequeteTest {

    @Test
    public void nbOccTest() throws IOException {
        RepresentationRequete RepReq = new RepresentationRequete(
                "Ceci est un test pour la classe RepresentationRequeteTest Ceci est est");
        assertEquals(3, RepReq.nbOcc("est"));
        assertEquals(2, RepReq.nbOcc("ceci"));
        assertEquals(1, RepReq.nbOcc("test"));
    }

    @Test
    public void motIndiceTest() throws IOException {
        RepresentationRequete RepReq = new RepresentationRequete(
                "Ceci est Ceci un test pour la classe RepresentationRequeteTest est est");
        assertEquals("ceci", RepReq.motIndice(0));
        assertEquals("est", RepReq.motIndice(1));
        assertEquals("un", RepReq.motIndice(2));
        assertNull(RepReq.motIndice(20));
    }

    @Test
    public void nbMots() throws IOException {
        RepresentationRequete RepReq = new RepresentationRequete(
                "Ceci est Ceci un test pour la classe RepresentationRequeteTest est est");
        assertEquals(8, RepReq.nbMots());
    }
}
 */