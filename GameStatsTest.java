import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;

public class TesteGameStats {

    private Game game;
    private ArrayList<Goal> goals;

    @Before
    public void setUp() {
        goals = new ArrayList<>();
        goals.add(new Goal("Team A"));
        goals.add(new Goal("Team B"));
        goals.add(new Goal("Team A"));
        goals.add(new Goal("Team A")); // Team A wins 3:1
        game = new Game("Team A", "Team B", goals);
    }

    @Test
    public void testWinningGoalForTeamA() {
        Goal winningGoal = GameStats.getWinningGoal(game);
        assertNotNull("Winning goal should not be null", winningGoal);
        assertEquals("Team A", winningGoal.getTeam());
        assertEquals("Winning goal should be Team A's second goal", goals.get(2), winningGoal);
    }

    @Test
    public void testDrawReturnsNull() {
        ArrayList<Goal> drawGoals = new ArrayList<>();
        drawGoals.add(new Goal("Team A"));
        drawGoals.add(new Goal("Team B"));
        Game drawGame = new Game("Team A", "Team B", drawGoals);
        assertNull("Should return null for a draw", GameStats.getWinningGoal(drawGame));
    }

    @Test
    public void testNoGoals() {
        ArrayList<Goal> emptyGoals = new ArrayList<>();
        Game noGoalGame = new Game("Team A", "Team B", emptyGoals);
        assertNull("Should return null when no goals were scored", GameStats.getWinningGoal(noGoalGame));
    }
}
