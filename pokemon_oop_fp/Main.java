import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        CardCollection collection = new CardCollection();

        try {
    collection.addCard(
        new TrainerCard(
            "Professor Mike",
            "Legendary",
            50000,
            "Draw 7 cards"
        )
    );

    collection.addCard(
        new EnergyCard(
            "Fire Energy",
            "Common",
            10000,
            "Fire"
        )
    );

} catch (DuplicateCardException e) {
    System.out.println(e.getMessage());
}

        boolean running = true;

TerminalUI.printTitle();

while (running) {

    TerminalUI.printMenu();

    int choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:

                    PokemonDatabase.displayPokedex();

System.out.print("Choose Pokémon number: ");
int pokemonNumber = Integer.parseInt(input.nextLine());

PokemonCard selectedPokemon =
        PokemonDatabase.getPokemonByNumber(pokemonNumber);

try {
    collection.addCard(selectedPokemon);

    System.out.println(
        selectedPokemon.getName() + " added successfully!"
    );

} catch (DuplicateCardException e) {
    System.out.println(e.getMessage());
}

                     break;

                case 2:
                    collection.displayAllCards();
                    break;

                case 3:

                    System.out.print("Enter card name to search: ");
                    String searchName = input.nextLine();

                    try {
                        System.out.println(
                                collection.searchCard(searchName)
                        );
                    } catch (CardNotFoundException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}