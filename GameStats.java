import java.util.ArrayList;

public class GameStats
{
    public static Goal getWinningGaol(Game theGame){
        if(theGame == null){
            return null;    
        }
        
        String home = theGame.getHomeTeam();
        String guest = theGame.getGuestTeam();
        ArrayList<Goal> goals = theGame.getAllGoals();
        
        int homeScore = 0;
        int guestScore = 0;
        
        
        for(Goal g : goals){
            
            
            if(g.getTeam().equals(home)){
                homeScore++;
            } else if(g.getTeam().equals(guest)){
                guestScore++;
            }
            
        }
        if(homeScore == guestScore){
            return null;
        }
        //Determin Winning Team and goals
        String winningTeam = (homeScore > guestScore) ? home : guest;
        int losingGoal = Math.min(homeScore, guestScore);
        int goalsNeededToWin = losingGoal + 1;
        
        
        int homeCount = 0;
        int guestCount = 0;
        
        for(Goal g : goals){
            if(g.getTeam().equals(home)){
                homeCount++;
            } else if(g.getTeam().equals(guest)){
                guestCount++;
            }
            
            //Winning Team reach decisive goal
            if(winningTeam.equals(home) && homeCount == goalsNeededToWin){
                return g;
            }
            if(winningTeam.equals(home) && guestCount == goalsNeededToWin){
                return g;
            }
        }
                
        return null;
    }
}