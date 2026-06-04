public class PokemonCard extends Card {

    private int hp;
    private String type;

    public PokemonCard(String name, String rarity, double price, int hp, String type) {

        super(name, rarity, price);

        this.hp = hp;
        this.type = type;
    }

    public int getHp() {
        return hp;
    }

    public String getType() {
        return type;
    }

    @Override
    public String getCardType() {
        return "Pokémon";
    }

    @Override
    public String toString() {
        return super.toString() +
               " | HP: " + hp +
               " | Type: " + type;
    }
}