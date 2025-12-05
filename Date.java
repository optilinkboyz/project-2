
/**
 * A date class with constructor and methods.
 *
 * @author Nelson Enoh
 * @version 04.10.25
 */
public class Date
{
    /**
     * This class represent a date in calendar with Year, Month and Day
     */
    private int year;
    private int month;
    private int day;
    
    /**
     * Create new object of the class in the constructor
     */
    
    public Date(int year, int month, int day)
    {
        this.year = year;
        this.month = month;
        this.day = day;
    }
    
    //Copy of the date class
    public Date copy(){
        return new Date(this.year, this.month, this.day);
    }
    
    
    //Setter to change the Reset the Date
    public void setDate(int year, int month, int day){
        this.year = year;
        this.month = month;
        this.day = day;
    }
    //Returns date as formated string dd.MM.yyyy
    public String getString()
    {
        return String.format("%02d.%02d.%04d", day, month, year);
    }
    
    /**
     * returns true is other date
     */
    
    public boolean isBefore(Date otherDate)
    {
        if(this.year < otherDate.year) return true;
        if(this.year > otherDate.year) return false;
        
        //Check month
        if(this.month < otherDate.month) return true;
        if(this.month > otherDate.month) return false;
        
        //compare days
        
        return this.day < otherDate.day;
    }
}