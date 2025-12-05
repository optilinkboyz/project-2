
/**
 * Write a description of class Turbine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Turbine
{
    private double maxPower;
    private double waterInlet;
    
    public Turbine(double maxPower, double waterInlet){
        this.maxPower = Math.max(0, maxPower);
        setWaterInlet(waterInlet);
    }
    
    public double getMaxPower(){
        return maxPower;
    }
    public void setWaterInlet(double waterInlet){
        if(waterInlet < 0.0){
            this.waterInlet = 0.0;
        } else if(waterInlet > 1.0){
            this.waterInlet = 1.0;
        } else{
            this.waterInlet = waterInlet;
        }
    }
    public double getCurrentPower(){
        return waterInlet * maxPower;
    }
}