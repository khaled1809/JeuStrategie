import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import modele.util.PlayerManager;
import modele.components.Player;
import modele.Game;

public class PlayerManagerTest {

    @Test
    public void testAddPlayer() {
        Game game = Game.getInstance();
        PlayerManager manager = game.getPlayerManager();
        Player player = new Player("TestPlayer");
        manager.addPlayer(player);
        assertEquals(1, manager.nbPlayers());
    }

    @Test
    public void testRemoveDeadPlayers() {
        Game game = Game.getInstance();
        PlayerManager manager = game.getPlayerManager();
        Player player = new Player("TestPlayer");
        player.damage(100); // Tue le joueur
        manager.addPlayer(player);
        manager.removeDeadPlayers();
        assertEquals(0, manager.nbPlayers());
    }
}

