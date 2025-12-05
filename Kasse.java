import java.util.ArrayList;
import java.util.*;

/**
 * Klasse Kasse zur Verwaltung von Muenzen
 *
 * R.Ortner, 3.10.2024
 */
public class Kasse
{
    private ArrayList<Muenze> dieM;
    private TreeMap<Integer, Integer> muenzen;
 
    /**
     * erstellt leer Kasse
     */
    public Kasse()
    {
        this.dieM = new ArrayList<>();
        muenzen = new TreeMap<>(Collections.reverseOrder());
    }

    /**
     * zahlt Muenze m in die Kasse ein
     */
    //modification to allow payout of higher amount
    public void einzahlen(Muenze m)
    {
        int wert = m.getWert();
        muenzen.put(wert, muenzen.getOrDefault(wert, 0) + 1);
    }
    
    /**
     * versucht, den Betrag in Muenzen auszuzahlen,
     * die zurueckgegeben werden
     */
    public ArrayList<Muenze> auszahlen(int betrag)
    {
        ArrayList<Muenze> auszahlung = new ArrayList<>();
        int i = this.dieM.size()-1;  // Index der letzten Muenze
        
        while(betrag>0&&i>=0)
        {
            if(this.dieM.get(i).getWert()<=betrag)
            {
                betrag = betrag - this.dieM.get(i).getWert();
                auszahlung.add(this.dieM.get(i));
                this.dieM.remove(i);
            }
            i--;
        }
        
        return auszahlung;
    
    }
    
    /**
     * gibt Gesamtbetrag in Kasse zurueck
     */
    public int getSumme()
    {
        int summe = 0;
        
        for(Muenze m:dieM)
            summe = summe + m.getWert();
            
        return summe;    
    }
    
    
}
