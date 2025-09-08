package dev.alejandro.house;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Tests unitarios de la clase PredefinedHouseType.
// Verificamos que cada tipo de casa predefinida se construya con los atributos correctos.

public class DirectorHouseTest {

    @Test
    void testLuxuryHouse() {
        DirectorHouse types = new DirectorHouse(new DefaultHouseBuilder());
        House luxury = types.buildLuxuryHouse();

        assertTrue(luxury.isHasPool(), "La casa de lujo debería tener piscina");
        assertTrue(luxury.isHasGarden(), "La casa de lujo debería tener jardín");
        assertTrue(luxury.isHasGarage(), "La casa de lujo debería tener garaje");
        assertTrue(luxury.isHasStatues(), "La casa de lujo debería tener estatuas");
    }

    @Test
    void testFamilyHouse() {
        DirectorHouse types = new DirectorHouse(new DefaultHouseBuilder());
        House family = types.buildFamilyHouse();

        assertFalse(family.isHasPool(), "La casa familiar NO debería tener piscina");
        assertTrue(family.isHasGarden(), "La casa familiar debería tener jardín");
        assertTrue(family.isHasGarage(), "La casa familiar debería tener garaje");
        assertFalse(family.isHasStatues(), "La casa familiar NO debería tener estatuas");
    }

    @Test
    void testSimpleHouse() {
        DirectorHouse types = new DirectorHouse(new DefaultHouseBuilder());
        House simple = types.buildSimpleHouse();

        assertFalse(simple.isHasPool(), "La casa simple NO debería tener piscina");
        assertFalse(simple.isHasGarden(), "La casa simple NO debería tener jardín");
        assertFalse(simple.isHasGarage(), "La casa simple NO debería tener garaje");
        assertFalse(simple.isHasStatues(), "La casa simple NO debería tener estatuas");
    }
}
