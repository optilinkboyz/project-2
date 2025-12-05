
/**
 * Klasse Kaffee (nicht zu testen)
 */
public class Kaffee
{
    private int zucker;  // Einheiten
    private boolean milch;   // mit Milch, ohne Milch
    private double menge; // in ml
    
    /**
     * gibt Zuckermenge des Kaffees zurueck
     */
    public int getZucker()
    {
        return this.zucker;
    }
    
    /**
     * gibt zurueck, ob Milch im Kaffee
     */
    public boolean getMilch()
    {
        return this.milch;
    }
    
    /**
     * gibt Menge des Kaffees zurueck
     */
    public double getMenge()
    {
        return this.menge;
    }


    /**
     * erstellt einen Kaffee ohne Milch und ohne Zucker
     */
    public Kaffee(boolean gross)
    {
        this.zucker = 0;
        this.milch = false;
        if(gross)
            this.menge = 50;
        else
            this.menge = 25;
    }

    /**
     * fuegt die angegebene Menge an Zucker hinzu
     */
    public void gibZuckerHinzu(int zucker)
    {
        this.zucker = this.zucker + zucker;
    }
    
    /**
     * fuegt Milch hinzu
     */
    public void gibMilchHinzu()
    {
        this.milch = true;
    }
}
