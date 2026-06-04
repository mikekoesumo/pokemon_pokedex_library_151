public class TerminalUI {

    public static void printTitle() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     Mike's Personal Pokémon Vault    ║");
        System.out.println("║     Personal Pokémon Creatures       ║");
        System.out.println("║     Original Gen.1 Pokédex 151       ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    public static void printMenu() {
        System.out.println();
        System.out.println("┌──────────────────────────────────────┐");
        System.out.println("│ 1. Add Pokémon                       │");
        System.out.println("│ 2. View Chosen Pokémon Stats         │");
        System.out.println("│ 3. Search Pokémons                   │");
        System.out.println("│ 4. Remove Pokémons                   │");
        System.out.println("│ 5. Show Total Collection Value (IDR) │");
        System.out.println("│ 6. Exit                              │");
        System.out.println("└──────────────────────────────────────┘");
        System.out.print("Choose option: ");
    }

    public static void printLine() {
        System.out.println("────────────────────────────────────────");
    }
}