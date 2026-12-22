public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Mechanical Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(24000.0);

        products[1] = new Product("Desk Lamp", "Lighting", 12500.0);

        products[2] = new Product();
        products[2].setName("Sketchbook");
        products[2].setCategory("Stationery");
        products[2].setPrice(3200.0);

        products[3] = new Product("Coffee Grinder", "Appliances", 38900.0);
        products[4] = new Product("Travel Mug", "Kitchenware", 6800.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
