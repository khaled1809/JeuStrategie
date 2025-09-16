package test.components;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import modele.components.Grid;

public class GridTest {

    @Test
    public void testGridInitialization() {
        Grid grid = Grid.getInstance();
        assertNotNull(grid.getCases());
    }

    @Test
    public void testValidCoordinates() {
        Grid grid = Grid.getInstance();
        assertTrue(grid.validCoordinates(5, 5));
        assertFalse(grid.validCoordinates(-1, 5)); // Hors limites
    }
}
