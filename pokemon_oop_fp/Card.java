public abstract class Card implements Valuable {

    private String name;
    private String rarity;
    private double price;

    public Card(String name, String rarity, double price) {
        this.name = name;
        this.rarity = rarity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getRarity() {
        return rarity;
    }

    public double getPrice() {
        return price;
    }
@Override
public double getValue() {
    return price;
}
    public abstract String getCardType();

    @Override
    public String toString() {
        return "Name: " + name +
               " | Rarity: " + rarity +
               " | Price: Rp " + price;
    }
}