package dev.alejandro.house;


// Interfaz que define los pasos de construcción de una casa.
// Cada método devuelve la misma interfaz para permitir el encadenamiento de métodos (fluent interface).
// Esto desacopla la definición de la construcción de la implementación concreta.
 
public interface IHouseBuilder {

    IHouseBuilder hasPool(boolean hasPool);
    IHouseBuilder hasGarden(boolean hasGarden);
    IHouseBuilder hasGarage(boolean hasGarage);
    IHouseBuilder hasStatues(boolean hasStatues);

    House build();
}
