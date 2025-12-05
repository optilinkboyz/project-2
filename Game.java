import java.util.*;

public class Game
{
    private String team1, team2;
    private TreeSet<Goal> goals;

    public Game(String t1, String t2, TreeSet<Goal> goals)
    {
        this.goals = goals;
        team1 = t1;
        team2 = t2;
    }
    
    public void addGoal(Goal g)
    {
        goals.add(g);
    }
    
    public String getHomeTeam()
    {
        return team1;
    }
    
    public String getGuestTeam()
    {
        return team2;
    }

    public ArrayList<Goal> getAllGoals()
    {
        ArrayList<Goal> li = new ArrayList<>(goals);
        return li;
    }
}
