package test.components;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import modele.components.Case;
import modele.components.Player;

public class CaseTest {

    @Test
    public void testCaseEmpty() {
        Case c = new Case(false);
        assertTrue(c.isEmpty());
    }

    @Test
    public void testCaseContainsPlayer() {
        Case c = new Case(false);
        Player p = new Player("Player1");
        c.setVal(p);
        assertFalse(c.isEmpty());
        assertTrue(c.containsPlayer());
    }
}
