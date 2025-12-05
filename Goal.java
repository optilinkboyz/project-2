
public class Goal implements Comparable<Goal>
{
    private int time;
    private String team;
    private String scorer;

    public Goal(int time, String t, String s)
    {
        this.time = time;
        team = t;
        scorer = s;
    }
    
    public String getTeam()
    {
        return team;
    }

    public String getScorer()
    {
        return scorer;
    }
    
    public boolean equals(Object ob)
    {
        if(ob instanceof Goal)
        {
            Goal g = (Goal)ob;
            return g.time==this.time;
        }
        
        return false;
    }
    
    public int compareTo(Goal g)
    {
        return this.time-g.time;
    }
    
    public String toString()
    {
        return time + " " + team + " " + scorer;
    }
}
