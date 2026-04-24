/*import java.io.IOException;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import inf353.MatriceIndexNaive;

public class MatriceIndexNaiveTest {
    @Test
    public void testConstructeur() {
        MatriceIndexNaive matriceIndexNaive = new MatriceIndexNaive(4, 4);
        for (int i = 0; i < matriceIndexNaive.nombreDocuments; i++) {
            for (int j = 0; j < matriceIndexNaive.nombreMots; j++) {
                assertEquals(matriceIndexNaive.val(i, j), 0);
            }
        }
    }

    @Test
    public void testConstructeur2() throws IOException {
        String path = "Tests/T1";
        MatriceIndexNaive matriceIndexNaive = new MatriceIndexNaive(path);
        int k = 1;
        for (int i = 0; i < matriceIndexNaive.nombreDocuments; i++) {
            for (int j = 0; j < matriceIndexNaive.nombreMots; j++) {
                assertEquals(matriceIndexNaive.val(i, j), k);
                k = k + 1;
            }
        }
    }
}*/
