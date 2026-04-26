package part1;

public class Driver1 {
    public static void main(String[] args) {
        System.out.println("- Starting Cafe Bakery Test -");
        System.out.println("Setting up Separate Chaining Table...\n");

        SeparateChainingHashST<String, Integer> bakery = new SeparateChainingHashST<>(5);

        System.out.println("[Adding food to the shelf]");
        bakery.put("Croissant", 4);
        bakery.put("Blueberry Muffin", 3);
        bakery.put("Plain Bagel", 2);
        bakery.put("Cake Slice", 5);

        System.out.println("\n[Checking prices]");
        System.out.println("Customer: How much is a Muffin?");
        System.out.println("Worker: That is $" + bakery.get("Blueberry Muffin"));

        System.out.println("Customer: Do you have any Donuts?");
        System.out.println("Worker: Let me look... " + bakery.get("Donut")); // Should be null

        System.out.println("\n[Food changes]");
        System.out.println("Someone bought the last Bagel. Removing it.");
        bakery.delete("Plain Bagel");

        System.out.println("The boss said to put Croissants on sale for $3.");
        bakery.put("Croissant", 3); // Update the price

        System.out.println("\n[Final Bakery Shelf Printout]");
        // This loop proves we can go through the whole table
        for (String food : bakery.keys()) {
            System.out.println("- " + food + ": $" + bakery.get(food));
        }

        System.out.println("\nBakery is closed. Test done!");
    }
}