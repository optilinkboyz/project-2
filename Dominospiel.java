import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Dominospiel
{
    
    //Method
    public static boolean isKorrekt(ArrayList<Dominostein> dieSteine){
        if(dieSteine == null || dieSteine.size() <= 1){
            return true;
        }
        Dominostein prevPoint = dieSteine.get(0);
        
        for(Dominostein currPoint : dieSteine.subList(1, dieSteine.size())){
            int[] p1 = prevPoint.getPunkte();
            int[] p2 = currPoint.getPunkte();
            
            boolean match = (p1[0] == p2[0] || p1[0] == p2[1] || 
             p1[1] == p2[0] || p1[1] == p2[1]);
             if(!match){
                 return false;
                }
                prevPoint = currPoint;
        }
        return true;
    }
    /**
     * Sorts dominoes by total points (ascending), then by difference (ascending)
     */
    public static void sort(List<Dominostein> dominoes){
        if(dominoes == null || dominoes.size() <= 1){
            return;
        }
        Collections.sort(dominoes, (d1, d2) -> {
            int[] p1 = d1.getPunkte();
            int[] p2 = d2.getPunkte();
            
            //Calculate totals
            int total1 = p1[0] + p1[1];
            int total2 = p2[0] + p2[1];
            
            //Compare by first total
            if(total1 != total2){
                return Integer.compare(total1, total2);
            }
            //if equal, compare by difference
            int diff1 = Math.abs(p1[0] - p1[1]);
            int diff2 = Math.abs(p2[0] - p2[1]);
            
            return Integer.compare(diff1, diff2);
        });
    }
}