/**
 * The ShoppingCart class stores information about the overall order.
 * Uses an array to store ItemOrders and supports discount calculation.
 */
public class ShoppingCart {
    private ItemOrder[] orders;
    private int orderCount;
    private boolean hasDiscount;

    /**
     * Constructor that takes the size of the cart and creates an empty array of item orders.
     * @param size the maximum number of item orders the cart can hold
     */
    public ShoppingCart(int size) {
        this.orders = new ItemOrder[size];
        this.orderCount = 0;
        this.hasDiscount = false;
    }

    /**
     * Adds an item order to the array, replacing any previous order for this item.
     * @param order the ItemOrder to add
     */
    public void add(ItemOrder order) {
        // Check if there's already an order for this item
        for (int i = 0; i < orderCount; i++) {
            if (orders[i].getItem() == order.getItem()) {
                // Replace the existing order
                orders[i] = order;
                return;
            }
        }
        // No existing order found, add new order if there's space
        if (orderCount < orders.length) {
            orders[orderCount] = order;
            orderCount++;
        }
    }

    /**
     * Sets whether or not this order gets a discount.
     * @param value true for 10% discount, false for no discount
     */
    public void setDiscount(boolean value) {
        this.hasDiscount = value;
    }

    /**
     * Returns the total cost of the shopping cart.
     * @return the total cost, with discount applied if applicable
     */
    public double getTotal() {
        double total = 0.0;
        for (int i = 0; i < orderCount; i++) {
            total += orders[i].getPrice();
        }
        if (hasDiscount) {
            total = total * 0.9;
        }
        return total;
    }
}
