/**
 * Stellt ein Werkstueck dar, das auf einem Fliessband befoerdert wird und mit einer  
 * Nummer gekennzeichnet ist.
 */
class Werkstueck
{
    private int nr;
    private boolean amFliessband; /* Gibt an, ob sich das Werkstueck auf dem Fliessband befindet. */
    
    /**
     * Erzeugt ein Werkstueck mit der angegebenen Nummer.
     */
    Werkstueck(int nr) {
        this.nr = nr;
        amFliessband = false;
    }
    
    /**
     * Liefert die Nummer des Werkstuecks.
     */
    int getNr() {
        return nr;
    }
    
    /**
     * Soll genau dann true liefern, wenn sich das Werkstueck am Fliessband befindet. 
     */
    boolean isAmFliessband() {
        return amFliessband;
    }
    
    /**
     * Teilt dem Werkstueck mit, dass es auf das Fliessband gelegt wird.
     */
    void kommtAufsFliessband() {
        amFliessband = true;
    }
    
    /**
     * Teilt dem Werkstueck mit, dass es vom Fliessband herunter genommen wird.
     */
    void verlaesstFliessband() {
        amFliessband = false;
    }
    
    
}
