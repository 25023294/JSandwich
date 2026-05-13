import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

/**
 * JSandwich.java
 * Sublime Sandwich Shop - Order & Pricing Application
 * The user selects a main ingredient and a bread type from list boxes.
 * The application calculates and displays the total price.
 */
public class JSandwich extends JFrame implements ListSelectionListener {

    // ── Sandwich data ──────────────────────────────────────────────────────────
    private static final String[] INGREDIENTS       = {"Grilled Chicken", "Smoked Salmon", "Roast Beef"};
    private static final double[] INGREDIENT_PRICES = {4.99, 6.49, 5.79};

    private static final String[] BREADS      = {"White", "Whole Wheat", "Rye", "Sourdough", "Ciabatta"};
    private static final double[] BREAD_PRICES = {0.00,   0.50,          0.50,  0.75,         0.75};

    // ── Swing components ───────────────────────────────────────────────────────
    private JList<String> ingredientList;
    private JList<String> breadList;
    private JLabel        priceLabel;
    private JLabel        summaryLabel;

    // ── Constructor ────────────────────────────────────────────────────────────
    public JSandwich() {
        setTitle("Sublime Sandwich Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        buildUI();
    }

    // ── Build the user interface ───────────────────────────────────────────────
    private void buildUI() {

        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(0xFFF8F0));

        // ── Header ────────────────────────────────────────────────────────────
        JLabel header = new JLabel("Sublime Sandwich Shop", SwingConstants.CENTER);
        header.setFont(new Font("Serif", Font.BOLD, 22));
        header.setForeground(new Color(0x6B2D0E));
        mainPanel.add(header, BorderLayout.NORTH);

        // ── Selection area (two list boxes side by side) ───────────────────────
        JPanel selectionPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        selectionPanel.setOpaque(false);

        // Ingredient list
        JPanel ingredientPanel = new JPanel(new BorderLayout(0, 6));
        ingredientPanel.setOpaque(false);

        JLabel ingredientLabel = new JLabel("Choose Main Ingredient:");
        ingredientLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        ingredientLabel.setForeground(new Color(0x3D1C00));

        ingredientList = new JList<>(INGREDIENTS);
        ingredientList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ingredientList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ingredientList.setBackground(Color.WHITE);
        ingredientList.setSelectionBackground(new Color(0xE8A56B));
        ingredientList.setSelectionForeground(new Color(0x3D1C00));
        ingredientList.setFixedCellHeight(30);
        ingredientList.addListSelectionListener(this);

        JScrollPane ingScroll = new JScrollPane(ingredientList);
        ingScroll.setBorder(BorderFactory.createLineBorder(new Color(0xC47B3A), 1));

        ingredientPanel.add(ingredientLabel, BorderLayout.NORTH);
        ingredientPanel.add(ingScroll,       BorderLayout.CENTER);

        // Bread list
        JPanel breadPanel = new JPanel(new BorderLayout(0, 6));
        breadPanel.setOpaque(false);

        JLabel breadLabel = new JLabel("Choose Bread Type:");
        breadLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        breadLabel.setForeground(new Color(0x3D1C00));

        breadList = new JList<>(BREADS);
        breadList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        breadList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        breadList.setBackground(Color.WHITE);
        breadList.setSelectionBackground(new Color(0xE8A56B));
        breadList.setSelectionForeground(new Color(0x3D1C00));
        breadList.setFixedCellHeight(30);
        breadList.addListSelectionListener(this);

        JScrollPane breadScroll = new JScrollPane(breadList);
        breadScroll.setBorder(BorderFactory.createLineBorder(new Color(0xC47B3A), 1));

        breadPanel.add(breadLabel,  BorderLayout.NORTH);
        breadPanel.add(breadScroll, BorderLayout.CENTER);

        selectionPanel.add(ingredientPanel);
        selectionPanel.add(breadPanel);
        mainPanel.add(selectionPanel, BorderLayout.CENTER);

        // ── Price / summary area ───────────────────────────────────────────────
        JPanel pricePanel = new JPanel(new GridLayout(2, 1, 0, 4));
        pricePanel.setBackground(new Color(0x3D1C00));
        pricePanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        summaryLabel = new JLabel("Select an ingredient and bread to see your order.", SwingConstants.CENTER);
        summaryLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        summaryLabel.setForeground(new Color(0xF5CFA0));

        priceLabel = new JLabel("Total: $0.00", SwingConstants.CENTER);
        priceLabel.setFont(new Font("Serif", Font.BOLD, 20));
        priceLabel.setForeground(new Color(0xFFD89E));

        pricePanel.add(summaryLabel);
        pricePanel.add(priceLabel);
        mainPanel.add(pricePanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // ── Handle list selection events ───────────────────────────────────────────
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        updatePrice();
    }

    // ── Calculate and display price ────────────────────────────────────────────
    private void updatePrice() {
        int ingIndex   = ingredientList.getSelectedIndex();
        int breadIndex = breadList.getSelectedIndex();

        if (ingIndex == -1 || breadIndex == -1) {
            priceLabel.setText("Total: $0.00");
            summaryLabel.setText("Select an ingredient and bread to see your order.");
            return;
        }

        String ingredient = INGREDIENTS[ingIndex];
        String bread      = BREADS[breadIndex];
        double total      = INGREDIENT_PRICES[ingIndex] + BREAD_PRICES[breadIndex];

        summaryLabel.setText(ingredient + " on " + bread + " bread");
        priceLabel.setText(String.format("Total:  $%.2f", total));
    }

    // ── Main entry point ───────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JSandwich().setVisible(true);
        });
    }
}
