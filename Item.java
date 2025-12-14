import java.text.NumberFormat;

/**
 * The Item class stores information about individual items in the catalog.
 * Items can have a regular price and optionally a bulk price for bulk purchases.
 */
public class Item {
    private String name;
    private double price;
    private int bulkQuantity;
    private double bulkPrice;
    private boolean hasBulkPrice;

    /**
     * Constructor that takes a name and a price as arguments.
     * @param name the name of the item
     * @param price the price of the item
     */
    public Item(String name, double price) {
        this.name = name;
        this.price = price;
        this.hasBulkPrice = false;
    }

    /**
     * Constructor that takes a name, single-item price, bulk quantity, and bulk price.
     * @param name the name of the item
     * @param price the single-item price
     * @param bulkQuantity the quantity required for bulk pricing
     * @param bulkPrice the price for the bulk quantity
     */
    public Item(String name, double price, int bulkQuantity, double bulkPrice) {
        this.name = name;
        this.price = price;
        this.bulkQuantity = bulkQuantity;
        this.bulkPrice = bulkPrice;
        this.hasBulkPrice = true;
    }

    /**
     * Returns the price for a given quantity of the item.
     * Takes into account bulk pricing if applicable.
     * @param quantity the number of items
     * @return the total price for the quantity
     */
    public double priceFor(int quantity) {
        if (hasBulkPrice) {
            int bulkSets = quantity / bulkQuantity;
            int remainder = quantity % bulkQuantity;
            return (bulkSets * bulkPrice) + (remainder * price);
        } else {
            return quantity * price;
        }
    }

    /**
     * Returns a String representation of this item.
     * Format: "name, $price" or "name, $price (bulkQty for $bulkPrice)" if bulk pricing exists.
     * @return string representation of the item
     */
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        String result = name + ", " + nf.format(price);
        if (hasBulkPrice) {
            result += " (" + bulkQuantity + " for " + nf.format(bulkPrice) + ")";
        }
        return result;
    }
}
