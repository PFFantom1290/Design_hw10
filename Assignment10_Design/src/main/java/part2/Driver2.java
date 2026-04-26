package part2;

public class Driver2 {
    public static void main(String[] args) {
        System.out.println("- Starting Cafe Cash Register Test -");
        System.out.println("Setting up Linear Probing Table...\n");

        LinearProbingHashST<String, Integer> menu = new LinearProbingHashST<>(10);

        System.out.println("[Adding drinks to the menu]");
        menu.put("Black Coffee", 3);
        menu.put("Latte", 5);
        menu.put("Green Tea", 4);
        menu.put("Hot Cocoa", 4);

        System.out.println("\n[Taking an order]");
        System.out.println("Customer: How much is a Latte?");
        System.out.println("Worker: That will be $" + menu.get("Latte"));

        System.out.println("Customer: Do you have Orange Juice?");
        System.out.println("Worker: Let me check... " + menu.get("Orange Juice")); // Should be null

        System.out.println("\n[Menu changes]");
        System.out.println("Oh no, we ran out of Cocoa. Removing it.");
        menu.delete("Hot Cocoa");

        System.out.println("The boss said to raise the price of Black Coffee.");
        menu.put("Black Coffee", 4); // Update the price

        System.out.println("\n[Final Cafe Menu Printout]");
        // This loop proves the linear probing table holds everything correctly
        for (String drink : menu.keys()) {
            System.out.println("- " + drink + ": $" + menu.get(drink));
        }

        System.out.println("\nShift is over. Test done!");
    }
}