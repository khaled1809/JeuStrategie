package test.controller;

import controller.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class AbstractModeleEcoutableTest {

    private AbstractModeleEcoutable modele;
    private boolean notified;

    @BeforeEach
    void setUp() {
        modele = new AbstractModeleEcoutable() {};
        notified = false;
    }

    @Test
    void testAjoutEcouteur() {
        Ecouteur ecouteur = e -> notified = true;
        modele.ajoutEcouteur(ecouteur);
        modele.fireChangement();
        assertTrue(notified, "L'écouteur doit être notifié après ajout.");
    }

    @Test
    void testRetraitEcouteur() {
        Ecouteur ecouteur = e -> notified = true;
        modele.ajoutEcouteur(ecouteur);
        modele.retraitEcouteur(ecouteur);
        modele.fireChangement();
        assertFalse(notified, "L'écouteur ne doit pas être notifié après retrait.");
    }
}
