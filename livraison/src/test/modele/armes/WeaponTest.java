package test.modele.armes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import modele.armes.Gun;

public class WeaponTest {

    @Test
    public void testWeaponAttributes() {
        Gun gun = new Gun("Pistol", 10, 5);
        assertEquals("Pistol", gun.getName());
        assertEquals(10, gun.getDamage());
        assertEquals(5, gun.getRange());
    }

    @Test
    public void testWeaponAmmo() {
        Gun gun = new Gun("Pistol", 10, 5);
        assertEquals(60, gun.getMunitions()); // Par défaut
        gun.diminuerMuntitions();
        assertEquals(59, gun.getMunitions());
    }
}
