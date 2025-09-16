package test.modele.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import modele.components.*;
import modele.armes.*;
import modele.strategy.weaponStrategy.*;
import modele.util.PlayerManager;
import modele.*;
import java.util.*;

public class WeaponBehaviorTest {

    private Player player;
    private Case[][] cases;
    private PlayerManager playerManager;

    @BeforeEach
    public void setUp() {
        // Configuration de l'environnement de test
        player = new Player("TestPlayer");
        player.addWeapon(new Gun("TestGun", 10, 5)); // Ajouter une arme
        playerManager = new PlayerManager(Game.getInstance());  // Utiliser un manager de joueur
        playerManager.addPlayer(player);

        // Créer une grille pour tester
        Grid grid = Grid.getInstance();
        cases = grid.getCases();
    }

    @Test
    public void testDirectionalShootBehavior() {
        Weapon weapon = new Gun("TestGun", 10, 5);  // Une arme avec portée et dégâts définis
        DirectionalShootBehavior directionalShootBehavior = new DirectionalShootBehavior(5, 10);

        // Tester un tir dans la direction "d" (droite)
        int startX = 2;
        int startY = 2;
        String direction = "d";

        // On suppose que la case à droite est vide ou contient un joueur
        directionalShootBehavior.execute(startX, startY, direction, cases, playerManager);

        // On vérifie que le joueur a été touché (si la logique du tir est implémentée correctement)
        assertTrue(player.getEnergy() < 100, "Le joueur doit avoir perdu de l'énergie après avoir été touché.");
    }

    @Test
    public void testExplosionBehavior() {
        Weapon weapon = new Bomb("ExplosionBomb", 10, 1, Integer.MAX_VALUE, false, player.getID());
        ExplosionBehavior explosionBehavior = new ExplosionBehavior(10);

        // Placer une bombe à une position donnée et tester l'explosion
        int startX = 3;
        int startY = 3;
        explosionBehavior.execute(startX, startY, "", cases, playerManager);

        // Vérifier que tous les joueurs dans la zone 3x3 autour de l'explosion ont subi des dégâts
        assertTrue(player.getEnergy() < 100, "Le joueur doit avoir perdu de l'énergie après l'explosion.");
    }

    @Test
    public void testWeaponBehaviorInterface() {
        WeaponBehavior directionalBehavior = new DirectionalShootBehavior(5, 10);
        WeaponBehavior explosionBehavior = new ExplosionBehavior(10);

        // Vérifier que les deux objets respectent l'interface WeaponBehavior
        assertTrue(directionalBehavior instanceof WeaponBehavior, "DirectionalShootBehavior doit implémenter WeaponBehavior.");
        assertTrue(explosionBehavior instanceof WeaponBehavior, "ExplosionBehavior doit implémenter WeaponBehavior.");
    }
}
