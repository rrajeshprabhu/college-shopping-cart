/**
 * The Catalog class stores information about a collection of Items.
 * Uses an array to store the items with a maximum capacity.
 */
public class Catalog {
    private String name;
    private Item[] items;
    private int itemCount;

    /**
     * Constructor that takes the name and maximum size of the catalog.
     * @param name the name of this catalog
     * @param size the maximum number of items this catalog can hold
     */
    public Catalog(String name, int size) {
        this.name = name;
        this.items = new Item[size];
        this.itemCount = 0;
    }

    /**
     * Adds an Item at the end of this catalog if there is space.
     * @param item the Item to add
     * @return true if the item was added, false if catalog is full
     */
    public boolean add(Item item) {
        if (itemCount < items.length) {
            items[itemCount] = item;
            itemCount++;
            return true;
        }
        return false;
    }

    /**
     * Returns the number of items in this catalog.
     * @return the item count
     */
    public int size() {
        return itemCount;
    }

    /**
     * Returns the Item with the given index (0-based).
     * @param index the index of the item to retrieve
     * @return the Item at the specified index
     */
    public Item get(int index) {
        return items[index];
    }

    /**
     * Returns the name of this catalog.
     * @return the catalog name
     */
    public String getName() {
        return name;
    }
}
