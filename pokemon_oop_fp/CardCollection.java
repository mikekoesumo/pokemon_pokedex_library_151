import java.util.ArrayList;

public class CardCollection {
    private ArrayList<Card> cards;

    public CardCollection() {
        cards = new ArrayList<>();
    }

    public void addCard(Card card) throws DuplicateCardException {
        for (Card c : cards) {
            if (c.getName().equalsIgnoreCase(card.getName())) {
                throw new DuplicateCardException("Card already exists in collection.");
            }
        }

        cards.add(card);
        System.out.println("Card added successfully.");
    }

    public Card searchCard(String name) throws CardNotFoundException {
        for (Card card : cards) {
            if (card.getName().equalsIgnoreCase(name)) {
                return card;
            }
        }

        throw new CardNotFoundException("Card not found.");
    }

    public void removeCard(String name) throws CardNotFoundException {
        Card card = searchCard(name);
        cards.remove(card);
        System.out.println("Card removed successfully.");
    }

    public void displayAllCards() {
        if (cards.isEmpty()) {
            System.out.println("No cards in collection.");
            return;
        }

        System.out.println("\n=== YOUR CARD COLLECTION ===");
        for (Card card : cards) {
            System.out.println(card);
        }
    }

    public double calculateTotalValue() {
        double total = 0;

        for (Card card : cards) {
            total += card.getValue();
        }

        return total;
    }
}