import java.util.ArrayList;


public class KeineAufeinanderfolgendenDubletten
{
    public ArrayList<Double> getCleanedSublist(ArrayList<Double> dieListe){
        ArrayList<Double> cleaned = new ArrayList<>();
        
        if(dieListe == null || dieListe.isEmpty()){
            return cleaned;
            
        }
        cleaned.add(dieListe.get(0));
        
        for(int i = 1; i < dieListe.size(); i++){
            double current = dieListe.get(i);
            double previous = dieListe.get(i - 1);
            
            if(current != previous){
                cleaned.add(current);
            }
        }
        
        return cleaned;
    }
    
    
}