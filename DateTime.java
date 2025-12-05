

public class DateTime
{
    private Date date;
    private Time time;
    
    
    /**
     * First Constructor
     */
    public DateTime(Date d, Time t)
    {
        this.date = d;
        this.time = t;
    }
    
    /**
     * Second Constructor
     */
    public DateTime(int year, int month, int day, int hours, int minutes)
    {
        this.date = new Date(year, month, day);
        this.time = new Time(hours, minutes);
    }
    
    /**
     * Reset date by calling setDate from the date class
     * 
     */
    public void setDate1(int year, int month, int day){
        this.date.setDate(year, month, day);
    }
    //Reset Date by replacing date object
    public void setDate2(Date aDate){
        this.date = aDate;
    }
    
    /**
     * Returns full timestamp as a formatted string
     */
    public String getString()
    {
        return date.getString() + " " + time.getString();
    }
    
    /**
     * Retruns true if this date is before another date
     */
    public boolean isBefore(DateTime otherDateTime)
    {
        if(this.date.isBefore(otherDateTime.date))
        {
            return true;
        } else if(otherDateTime.date.isBefore(this.date)){
        return false;
    }
    
    return this.time.isBefore(otherDateTime.time);
}
}