package dev.alejandro.house;


// Clase que representa la entidad House.
// Contiene las propiedades que una casa puede tener: piscina, jardín, garaje y estatuas.
// Antes del patrón Builder, tendríamos múltiples constructores con diferentes combinaciones de atributos.
// Con Builder, evitamos ese problema y mantenemos el código limpio.
 
public class House {

    private boolean hasPool;
    private boolean hasGarden;
    private boolean hasGarage;
    private boolean hasStatues;

    // Getters y setters
    public boolean isHasPool() {
        return hasPool;
    }

    public void setHasPool(boolean hasPool) {
        this.hasPool = hasPool;
    }

    public boolean isHasGarden() {
        return hasGarden;
    }

    public void setHasGarden(boolean hasGarden) {
        this.hasGarden = hasGarden;
    }

    public boolean isHasGarage() {
        return hasGarage;
    }

    public void setHasGarage(boolean hasGarage) {
        this.hasGarage = hasGarage;
    }

    public boolean isHasStatues() {
        return hasStatues;
    }

    public void setHasStatues(boolean hasStatues) {
        this.hasStatues = hasStatues;
    }

    @Override
    public String toString() {
        return "House{" +
                "hasPool=" + hasPool +
                ", hasGarden=" + hasGarden +
                ", hasGarage=" + hasGarage +
                ", hasStatues=" + hasStatues +
                '}';
    }
}