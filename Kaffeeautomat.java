import java.util.ArrayList;

/**
 * Ein Kaffeeautomat zum Testen
 */
public class Kaffeeautomat
{
    private int preis;
    private int einwurf;
    private int gesamt;
    private int zucker; 
    private boolean milch; 
    private Kasse kasse;
    
    /**
     * Constructor for objects of class Kaffeeautomat
     */
    public Kaffeeautomat(int preis)
    {
        this.preis = preis;
        gesamt = 0;
        this.kasse = new Kasse();
        this.zucker = 2;
        this.milch = true;
        this.einwurf = 0;
    }

    /**
     * aendert Milchwunsch des Benutzers 
     */
    //can shorten
    public boolean milch()
    {
        this.milch = !this.milch;
        return this.milch;
    }
    
    /**
     * drueckt "mehr Zucker"-Taste
     */
    public void mehrZucker()
    {
        this.zucker++;
    }
    
    /**
     * drueckt "weniger Zucker"-Taste
     */
    //Bugg 1
    public void wenigerZucker()
    {
        if(this.zucker > 0)
            this.zucker--;  
    }
   
    /**
     * wirft Muenze mit Wert betrag ein
     */
    //Bugg 2 add check
    public void einwerfen(Muenze m){
        if(m != null && m.getWert() > 0){
            kasse.einzahlen(m);
        } else {
            System.out.println("Invalid coin");
        }
    }
   
    /**
     * gibt Verlaengerten zurueck
     */
    public Kaffee gibGrossen()
    {
        Kaffee k = null;
        
        if(einwurf >= preis){
             k = new Kaffee(true);
             k.gibZuckerHinzu(this.zucker);
             if(this.milch){
                 k.gibMilchHinzu(); 
                }
                
                gesamt += preis;
                einwurf -= preis;  
                this.zucker = 2;
                this.milch = true;
        }
         return k;
    }
    
    /**
     *  gibt Espresso zurueck
     */
    public Kaffee gibKleinen()
    {
        Kaffee k = null;
        
        if(einwurf >= preis){
             k = new Kaffee(false);
             k.gibZuckerHinzu(this.zucker);
             if(this.milch){
                 k.gibMilchHinzu(); 
                }
                gesamt += preis;
                einwurf -= preis;
                this.zucker = 2;
                this.milch = true;
        }
        return k;
    }
    
    /**
     * Return all remaining Coins
     */
    public ArrayList<Muenze> getWechselgeld(){
        int restbetrag = kasse.getSumme();
        return kasse.auszahlen(restbetrag);
    }
    
}
