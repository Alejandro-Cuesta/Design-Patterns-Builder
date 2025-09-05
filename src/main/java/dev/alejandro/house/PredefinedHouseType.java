package dev.alejandro.house;

// Clase que utiliza un Builder para construir casas con configuraciones predefinidas.
// Permite encapsular combinaciones comunes de atributos y evita duplicar código(No se si lo necesito o no)

public class PredefinedHouseType {

    private final IHouseBuilder builder;

    public PredefinedHouseType(IHouseBuilder builder) {
        this.builder = builder;
    }

    public House buildLuxuryHouse() {
        return builder
                .hasPool(true)
                .hasGarden(true)
                .hasGarage(true)
                .hasStatues(true)
                .build();
    }

    public House buildFamilyHouse() {
        return builder
                .hasPool(false)
                .hasGarden(true)
                .hasGarage(true)
                .hasStatues(false)
                .build();
    }

    public House buildSimpleHouse() {
        return builder
                .hasPool(false)
                .hasGarden(false)
                .hasGarage(false)
                .hasStatues(false)
                .build();
    }
}