public class TrainerCard extends Card {
    private String effect;

    public TrainerCard(String name, String rarity, double price, String effect) {
        super(name, rarity, price);
        this.effect = effect;
    }

    @Override
    public String getCardType() {
        return "Trainer";
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Effect: " + effect;
    }
}