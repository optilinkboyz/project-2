

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;


public class KasseTest
{
    private Kasse kasse;
    
    
    
    @Test
    public void testEmptyKasse(){
        Kasse leer = new Kasse();
        //ArrayList<Muenze> auszahlung = leer.auszahlung(5);
        //assertTrue("Empty kasse cannot pay out", auszahlung.isEmpty());
        assertEquals(0, leer.getSumme());
        
    }
}