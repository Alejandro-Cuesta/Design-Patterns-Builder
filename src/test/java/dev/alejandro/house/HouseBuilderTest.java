package dev.alejandro.house;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Tests unitarios del Builder concreto (DefaultHouseBuilder).
// Verificamos que los métodos encadenados construyen correctamente una instancia personalizada de House.

public class HouseBuilderTest {

    @Test
    void testBuildCustomHouse() {
        DefaultHouseBuilder builder = new DefaultHouseBuilder();

        House house = builder
                .hasPool(true)
                .hasGarden(false)
                .hasGarage(true)
                .hasStatues(false)
                .build();

        assertTrue(house.isHasPool(), "La casa debería tener piscina");
        assertFalse(house.isHasGarden(), "La casa NO debería tener jardín");
        assertTrue(house.isHasGarage(), "La casa debería tener garaje");
        assertFalse(house.isHasStatues(), "La casa NO debería tener estatuas");
    }

    @Test
    void testEmptyHouseByDefault() {
        DefaultHouseBuilder builder = new DefaultHouseBuilder();

        House house = builder.build();

        assertFalse(house.isHasPool(), "Por defecto, la casa no debería tener piscina");
        assertFalse(house.isHasGarden(), "Por defecto, la casa no debería tener jardín");
        assertFalse(house.isHasGarage(), "Por defecto, la casa no debería tener garaje");
        assertFalse(house.isHasStatues(), "Por defecto, la casa no debería tener estatuas");
    }
}