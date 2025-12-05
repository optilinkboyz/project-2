import java.util.ArrayList;

/**
 * Write a description of class WaterPowerPlant here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterPowerPlant
{
    private ArrayList<Turbine> turbines;
    
    public WaterPowerPlant(int noTurbines, double maxPower){
        turbines = new ArrayList<>();
        for(int i = 0; i < noTurbines; i++){
            turbines.add(new Turbine(maxPower, 0.0));
        }
        
    }
    
    public double getCurrentPower(){
        double sum = 0.0;
        for(Turbine t : turbines){
            sum += t.getCurrentPower();
        }
        return sum;
    }
    
    public Turbine replaceTurbine(int n, Turbine newTurbine){
        if(n < 0 || n >= turbines.size()){
            return null;
        }
        return turbines.set(n, newTurbine);
    }
    
    public boolean producePower(double power){
        double maxTotal = 0.0;
        for(Turbine t : turbines){
            maxTotal =
        }
    }
    
}