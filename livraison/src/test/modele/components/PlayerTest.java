package test.components;

import modele.armes.*;
import modele.strategy.playerStrategy.*;
import modele.components.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player player;
    private Weapon weapon;

    @BeforeEach
    void setUp() {
        // Initialisation d'un joueur avec un comportement aléatoire et une arme factice
        weapon = new Weapon("TestWeapon", 10, 5, 10) {
            @Override
            protected void initializeStrategy() {
                // Pas de stratégie spécifique pour l'arme factice
            }
        };
        List<Weapon> weapons = new ArrayList<>();
        weapons.add(weapon);
        player = new Player("TestPlayer", weapons, new RandomBehaviour());
    }

    @Test
    void testInitialState() {
        assertEquals("TestPlayer1", player.getName());
        assertTrue(player.isAlive());
        assertEquals(100, player.getEnergy()); // Constants.INITIAL_ENERGY par défaut
        assertFalse(player.isShieldActive());
        assertEquals(1, player.getWeapons().size());
    }

    @Test
    void testActivateShield() {
        assertFalse(player.isShieldActive());
        player.activateShield();
        assertTrue(player.isShieldActive());
        player.activateShield(); // Réactivation inutile
        assertTrue(player.isShieldActive());
    }

    @Test
    void testDamageWithShield() {
        player.activateShield();
        player.damage(20); // Aucun dommage à cause du bouclier
        assertEquals(100, player.getEnergy()); // Toujours à l'énergie initiale
        assertFalse(player.isShieldActive()); // Bouclier désactivé après usage
    }

    @Test
    void testDamageWithoutShield() {
        player.damage(20);
        assertEquals(80, player.getEnergy()); // Réduction d'énergie
        assertTrue(player.isAlive());
    }

    @Test
    void testLethalDamage() {
        player.damage(100); // Dégâts létaux
        assertEquals(0, player.getEnergy()); // Énergie réduite à zéro
        assertFalse(player.isAlive()); // Le joueur est mort
    }

    @Test
    void testAddAmmo() {
        assertEquals(10, weapon.getMunitions());
        player.addAmmo(5);
        assertEquals(15, weapon.getMunitions());
    }

    @Test
    void testMove() {
        player.move();
        assertEquals(95, player.getEnergy()); // Constants.MOVE_COST = 5
    }

    @Test
    void testHeal() {
        player.damage(50); // Réduction de l'énergie
        assertEquals(50, player.getEnergy());
        player.heal(30);
        assertEquals(80, player.getEnergy());
    }

    @Test
    void testGetRandomWeapon() {
        Weapon randomWeapon = player.getRandomWeapon();
        assertNotNull(randomWeapon);
        assertEquals("TestWeapon", randomWeapon.getName());
    }
}
