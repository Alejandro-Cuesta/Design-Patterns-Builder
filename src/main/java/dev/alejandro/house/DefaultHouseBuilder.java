package dev.alejandro.house;


//  Builder concreto que implementa la interfaz IHouseBuilder.
//  Mantiene una instancia de House interna que va configurando paso a paso.
 
public class DefaultHouseBuilder implements IHouseBuilder {

    private final House house;

    public DefaultHouseBuilder() {
        this.house = new House();
    }

    @Override
    public IHouseBuilder hasPool(boolean hasPool) {
        house.setHasPool(hasPool);
        return this;
    }

    @Override
    public IHouseBuilder hasGarden(boolean hasGarden) {
        house.setHasGarden(hasGarden);
        return this;
    }

    @Override
    public IHouseBuilder hasGarage(boolean hasGarage) {
        house.setHasGarage(hasGarage);
        return this;
    }

    @Override
    public IHouseBuilder hasStatues(boolean hasStatues) {
        house.setHasStatues(hasStatues);
        return this;
    }

    @Override
    public House build() {
        return this.house;
    }
}