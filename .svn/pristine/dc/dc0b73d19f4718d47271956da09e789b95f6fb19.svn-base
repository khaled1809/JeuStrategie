package test.modele.strategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import modele.components.Player;
import modele.actions.*;
import modele.strategy.playerStrategy.*;
import modele.armes.Gun;

import java.util.Collections;

public class PlayerStrategyTest {

    @Test
    public void testStrategieAggressiveAvecArme() {
        Player joueur = new Player("JoueurTest");
        joueur.addWeapon(new Gun("ArmeTest", 10, 5)); // Ajouter une arme
        PlayerStrategy strategie = new Aggressive();

        Action action = strategie.getAction(joueur);

        assertTrue(action instanceof ShootAction, "La stratégie agressive doit privilégier le tir.");
        assertEquals("t", action.getActionType(), "Le type d'action doit être 't' pour tirer.");
    }

    @Test
    public void testStrategieAggressiveSansArme() {
        Player joueur = new Player("JoueurTest");
        PlayerStrategy strategie = new Aggressive();

        Action action = strategie.getAction(joueur);

        assertTrue(action instanceof MoveAction, "La stratégie agressive doit se déplacer si aucune arme n'est disponible.");
        assertEquals("m", action.getActionType(), "Le type d'action doit être 'm' pour se déplacer.");
    }

    @Test
    public void testStrategieDefensiveAvecEnergieFaible() {
        Player joueur = new Player("JoueurTest");
        joueur.damage(60); // Réduire l'énergie en dessous de 50
        PlayerStrategy strategie = new Defensive();

        Action action = strategie.getAction(joueur);

        assertTrue(action instanceof ShieldAction, "La stratégie défensive doit activer le bouclier si l'énergie est faible.");
        assertEquals("s", action.getActionType(), "Le type d'action doit être 's' pour activer le bouclier.");
    }

    @Test
    public void testStrategieDefensiveAvecEnergieElevée() {
        Player joueur = new Player("JoueurTest");
        PlayerStrategy strategie = new Defensive();

        Action action = strategie.getAction(joueur);

        assertTrue(action instanceof MoveAction, "La stratégie défensive doit se déplacer si l'énergie est suffisante.");
        assertEquals("m", action.getActionType(), "Le type d'action doit être 'm' pour se déplacer.");
    }

    @Test
    public void testStrategieOffensive() {
        Player joueur = new Player("JoueurTest");
        joueur.addWeapon(new Gun("ArmeTest", 10, 5)); // Ajouter une arme
        PlayerStrategy strategie = new Offensive();

        Action action = strategie.getAction(joueur);

        assertTrue(action instanceof ShootAction || action instanceof MoveAction,
                "La stratégie offensive peut soit tirer, soit se déplacer.");
    }

    @Test
    public void testStrategieAleatoire() {
        Player joueur = new Player("JoueurTest");
        joueur.addWeapon(new Gun("ArmeTest", 10, 5)); // Ajouter une arme
        PlayerStrategy strategie = new RandomBehaviour();

        Action action = strategie.getAction(joueur);

        assertNotNull(action, "La stratégie aléatoire doit toujours retourner une action.");
        assertTrue(action instanceof MoveAction || action instanceof ShootAction ||
                action instanceof ShieldAction || action instanceof RienAction,
                "La stratégie aléatoire doit choisir une action valide.");
    }
}
