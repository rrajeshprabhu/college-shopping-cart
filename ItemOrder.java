/**
 * The ItemOrder class stores information about a particular item
 * and the quantity ordered for that item.
 */
public class ItemOrder {
    private Item item;
    private int quantity;

    /**
     * Constructor that creates an item order for the given item and quantity.
     * @param item the Item being ordered
     * @param quantity the quantity of the item
     */
    public ItemOrder(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    /**
     * Returns the cost for this item order.
     * @return the total price for this order
     */
    public double getPrice() {
        return item.priceFor(quantity);
    }

    /**
     * Returns a reference to the Item in this order.
     * @return the Item object
     */
    public Item getItem() {
        return item;
    }
}
