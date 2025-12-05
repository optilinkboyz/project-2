import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;

public class TesteKaffeeautomat {

    private Kaffeeautomat automat;

    @Before
    public void setUp() {
        automat = new Kaffeeautomat(100); // price = 100 cents
    }

    @Test
    public void testEinwerfenUndWechselgeld() {
        automat.einwerfen(new Muenze(50));
        automat.einwerfen(new Muenze(50));

        ArrayList<Muenze> rueckgeld = automat.getWechselgeld();
        int sum = 0;
        for (Muenze m : rueckgeld) sum += m.getWert();

        assertEquals("Total change returned", 100, sum);
    }

    @Test
    public void testGibKleinenMitGenugGeld() {
        automat.einwerfen(new Muenze(100));
        Kaffee k = automat.gibKleinen();
        assertNotNull("Should return coffee when enough money inserted", k);
    }

    @Test
    public void testGibGrossenNichtGenugGeld() {
        automat.einwerfen(new Muenze(50));
        Kaffee k = automat.gibGrossen();
        assertNull("Should return null when not enough money inserted", k);
    }

    @Test
    public void testMehrUndWenigerZucker() {
        automat.mehrZucker();
        automat.wenigerZucker(); // back to 2
        automat.wenigerZucker(); // now 1
        // using reflection to verify sugar value
        assertEquals(1, getPrivateZucker(automat));
    }

    // Reflection utility to read private "zucker" field
    private int getPrivateZucker(Kaffeeautomat ka) {
        try {
            java.lang.reflect.Field field = Kaffeeautomat.class.getDeclaredField("zucker");
            field.setAccessible(true);
            return field.getInt(ka);
        } catch (Exception e) {
            return -1;
        }
    }
}
