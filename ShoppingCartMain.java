// ShoppingCartMain - Tech Gadgets Catalog
// Custom items for extra credit submission

public class ShoppingCartMain {
    public static void main(String[] args) {
        Catalog list = new Catalog("Tech Gadgets Store", 12);

        // Smartphones and accessories
        list.add(new Item("iPhone 15 Pro Case", 29.99, 3, 75.00));
        list.add(new Item("USB-C Charging Cable", 12.99, 5, 49.99));
        list.add(new Item("Wireless Earbuds", 79.99));

        // Computer accessories
        list.add(new Item("Mechanical Keyboard", 149.99));
        list.add(new Item("Gaming Mouse", 59.99, 2, 99.99));
        list.add(new Item("4K Monitor", 349.99));
        list.add(new Item("Laptop Stand", 45.99));

        // Smart home
        list.add(new Item("Smart LED Bulb", 14.99, 4, 49.99));
        list.add(new Item("Smart Plug", 9.99, 6, 45.00));
        list.add(new Item("Bluetooth Speaker", 39.99, 2, 69.99));

        // Storage
        list.add(new Item("256GB USB Flash Drive", 24.99, 3, 59.99));
        list.add(new Item("1TB External SSD", 89.99));

        ShoppingCartGUI cartGUI = new ShoppingCartGUI(list);
    }
}
