
/**
 * Write a description of class Time here.
 *
 * @author Nelson Enoh
 * @version 04.10.25
 */
public class Time
{
    private int hours;
    private int minutes;
    
    //Constructor
    
    public Time(int hours, int minutes)
    {
        this.hours = hours;
        this.minutes = minutes;
    }
    //Time copy
    public Time copy(){
        return new Time(this.hours, this.minutes);
    }
    //Returns the time as a formated string HH:MM
    
    public String getString()
    {
        return String.format("%02d:%02d", hours, minutes);
    }
    
    /**
     * Returns true if this time is before another time
     * 
     */
    
    public boolean isBefore(Time otherTime)
    {
        if(this.hours < otherTime.hours) return true;
        if(this.minutes > otherTime.minutes) return false;
        
        return this.minutes < otherTime.minutes;
    }
}