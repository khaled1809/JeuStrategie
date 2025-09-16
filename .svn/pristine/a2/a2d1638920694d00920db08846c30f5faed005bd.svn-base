package test.controller;


import modele.Game;
import controller.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class GameControllerTest {

    private GameController controller;
    private Game mockGame;

    @BeforeEach
    void setUp() {
        mockGame = mock(Game.class); // Utilisation d'un mock pour le modèle
        controller = new GameController(mockGame);
    }

    @Test
    void testHandleNextTurn() {
        controller.handleNextTurn();
        verify(mockGame, times(1)).advanceTurn(); // Vérifie que advanceTurn est appelé une fois
    }
}
