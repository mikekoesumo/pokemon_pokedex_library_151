public class EnergyCard extends Card {
    private String energyType;

    public EnergyCard(String name, String rarity, double price, String energyType) {
        super(name, rarity, price);
        this.energyType = energyType;
    }

    @Override
    public String getCardType() {
        return "Energy";
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Energy Type: " + energyType;
    }
}