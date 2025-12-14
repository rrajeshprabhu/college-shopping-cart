import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCartGUI extends JFrame {

    private Catalog catalog;
    private ShoppingCart cart;

    private JComboBox<Item> itemBox;
    private JSpinner quantitySpinner;
    private JButton addButton;
    private JCheckBox discountCheckBox;
    private JTextArea cartArea;
    private JLabel totalLabel;

    // For displaying the cart contents in the GUI (separate from ShoppingCart internals)
    private Map<Item, Integer> cartQuantities = new LinkedHashMap<>();

    private NumberFormat nf = NumberFormat.getCurrencyInstance();

    public ShoppingCartGUI(Catalog catalog) {
        super(catalog.getName());
        this.catalog = catalog;
        this.cart = new ShoppingCart(100); // big enough for demo

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(createTopPanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        itemBox = new JComboBox<>();
        for (int i = 0; i < catalog.size(); i++) {
            itemBox.addItem(catalog.get(i));
        }

        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 0, 999, 1));
        addButton = new JButton("Add / Update");

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addOrUpdateItem();
            }
        });

        discountCheckBox = new JCheckBox("Apply 10% discount");
        discountCheckBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cart.setDiscount(discountCheckBox.isSelected());
                updateTotal();
            }
        });

        panel.add(new JLabel("Item:"));
        panel.add(itemBox);
        panel.add(new JLabel("Qty:"));
        panel.add(quantitySpinner);
        panel.add(addButton);
        panel.add(discountCheckBox);

        return panel;
    }

    private JScrollPane createCenterPanel() {
        cartArea = new JTextArea(10, 40);
        cartArea.setEditable(false);
        cartArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(cartArea);
        return scroll;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalLabel = new JLabel("Total: " + nf.format(0.0));
        panel.add(totalLabel);
        return panel;
    }

    private void addOrUpdateItem() {
        Item item = (Item) itemBox.getSelectedItem();
        if (item == null) {
            return;
        }

        int qty = (Integer) quantitySpinner.getValue();

        // Update ShoppingCart
        cart.add(new ItemOrder(item, qty));

        // Update GUI's model of quantities
        if (qty == 0) {
            cartQuantities.remove(item);
        } else {
            cartQuantities.put(item, qty);
        }

        updateCartArea();
        updateTotal();
    }

    private void updateCartArea() {
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Item, Integer> entry : cartQuantities.entrySet()) {
            Item item = entry.getKey();
            int qty = entry.getValue();
            double linePrice = item.priceFor(qty);

            sb.append(qty)
                    .append(" x ")
                    .append(item.toString())
                    .append(" = ")
                    .append(nf.format(linePrice))
                    .append("\n");
        }

        cartArea.setText(sb.toString());
    }

    private void updateTotal() {
        totalLabel.setText("Total: " + nf.format(cart.getTotal()));
    }

    // Simple demo main: adjust items however you like
    public static void main(String[] args) {
        Catalog catalog = new Catalog("Sample Catalog", 10);
        catalog.add(new Item("Kiwi", 0.54));
        catalog.add(new Item("Orange", 2.50));
        catalog.add(new Item("Banana", 0.99, 5, 2.00));
        catalog.add(new Item("Peach", 1.33, 4, 4.00));
        catalog.add(new Item("Grapes", 3.49));
        catalog.add(new Item("Apples", 1.25, 6, 6.50));

        new ShoppingCartGUI(catalog);
    }
}