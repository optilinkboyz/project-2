import java.util.ArrayList;

/**
 * Write a description of class Punktwolke here.
 *
 * @author Nelson Enoh
 * @version 
 */
public class Punktwolke
{
    public static ArrayList<Punkt> getClosestPair(ArrayList<Punkt> dieP){
        
        ArrayList<Punkt> closestPair = new ArrayList<>();
        
        if(dieP == null || dieP.size() < 2){
            return closestPair;
        }
        double minDistance = Double.Max_Value;
        Punkt p1 = null, p2 = null;
        
    }
}