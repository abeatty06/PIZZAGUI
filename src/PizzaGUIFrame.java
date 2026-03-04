import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PizzaGUIFrame extends JFrame {

    // Panels
    private JPanel crustPanel, sizePanel, toppingsPanel, outputPanel, buttonPanel;

    // Crust radio buttons
    private JRadioButton thinCrust, regularCrust, deepDishCrust;
    private ButtonGroup crustGroup;

    // Size combo box
    private JComboBox<String> sizeCombo;

    // Toppings checkboxes
    private JCheckBox topping1, topping2, topping3, topping4, topping5, topping6;

    // Output area
    private JTextArea outputArea;

    // Buttons
    private JButton orderButton, clearButton, quitButton;

    public PizzaGUIFrame() {
        setTitle("Pizza Order Form");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        buildCrustPanel();
        buildSizePanel();
        buildToppingsPanel();
        buildOutputPanel();
        buildButtonPanel();

        // Layout (not one vertical stack)
        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.add(crustPanel);
        topPanel.add(sizePanel);

        JPanel middlePanel = new JPanel(new BorderLayout());
        middlePanel.add(toppingsPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(middlePanel, BorderLayout.CENTER);
        add(outputPanel, BorderLayout.EAST);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void buildCrustPanel() {
        crustPanel = new JPanel();
        crustPanel.setBorder(new TitledBorder("Crust Type"));

        thinCrust = new JRadioButton("Thin");
        regularCrust = new JRadioButton("Regular");
        deepDishCrust = new JRadioButton("Deep-dish");

        crustGroup = new ButtonGroup();
        crustGroup.add(thinCrust);
        crustGroup.add(regularCrust);
        crustGroup.add(deepDishCrust);

        crustPanel.add(thinCrust);
        crustPanel.add(regularCrust);
        crustPanel.add(deepDishCrust);
    }

    private void buildSizePanel() {
        sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder("Pizza Size"));

        String[] sizes = {"Small", "Medium", "Large", "Super"};
        sizeCombo = new JComboBox<>(sizes);

        sizePanel.add(sizeCombo);
    }

    private void buildToppingsPanel() {
        toppingsPanel = new JPanel();
        toppingsPanel.setBorder(new TitledBorder("Toppings ($1 each)"));
        toppingsPanel.setLayout(new GridLayout(3, 2));

        topping1 = new JCheckBox("Pepperoni");
        topping2 = new JCheckBox("Mushrooms");
        topping3 = new JCheckBox("Onions");
        topping4 = new JCheckBox("Bacon");
        topping5 = new JCheckBox("Pineapple");
        topping6 = new JCheckBox("Dragon Scales");

        toppingsPanel.add(topping1);
        toppingsPanel.add(topping2);
        toppingsPanel.add(topping3);
        toppingsPanel.add(topping4);
        toppingsPanel.add(topping5);
        toppingsPanel.add(topping6);
    }

    private void buildOutputPanel() {
        outputPanel = new JPanel();
        outputPanel.setBorder(new TitledBorder("Receipt"));

        outputArea = new JTextArea(25, 25);
        outputArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        outputPanel.add(scrollPane);
    }

    private void buildButtonPanel() {
        buttonPanel = new JPanel();

        orderButton = new JButton("Order");
        clearButton = new JButton("Clear");
        quitButton = new JButton("Quit");

        orderButton.addActionListener(new OrderButtonListener());
        clearButton.addActionListener(new ClearButtonListener());
        quitButton.addActionListener(new QuitButtonListener());

        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);
    }

    private class OrderButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            // Validate crust
            String crust = "";
            if (thinCrust.isSelected()) crust = "Thin";
            else if (regularCrust.isSelected()) crust = "Regular";
            else if (deepDishCrust.isSelected()) crust = "Deep-dish";
            else {
                JOptionPane.showMessageDialog(null, "Please select a crust type.");
                return;
            }

            // Size + base price
            String size = (String) sizeCombo.getSelectedItem();
            double basePrice = switch (size) {
                case "Small" -> 8.00;
                case "Medium" -> 12.00;
                case "Large" -> 16.00;
                case "Super" -> 20.00;
                default -> 0;
            };

            // Toppings
            ArrayList<String> toppings = new ArrayList<>();
            if (topping1.isSelected()) toppings.add("Pepperoni");
            if (topping2.isSelected()) toppings.add("Mushrooms");
            if (topping3.isSelected()) toppings.add("Onions");
            if (topping4.isSelected()) toppings.add("Bacon");
            if (topping5.isSelected()) toppings.add("Pineapple");
            if (topping6.isSelected()) toppings.add("Dragon Scales");

            if (toppings.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select at least one topping.");
                return;
            }

            double toppingsCost = toppings.size() * 1.00;
            double subtotal = basePrice + toppingsCost;
            double tax = subtotal * 0.07;
            double total = subtotal + tax;

            // Build receipt
            StringBuilder receipt = new StringBuilder();
            receipt.append("=========================================\n");
            receipt.append("Type of Crust & Size        Price\n");
            receipt.append(crust + " / " + size + "          $" + String.format("%.2f", basePrice) + "\n\n");

            receipt.append("Ingredients                 Price\n");
            for (String t : toppings) {
                receipt.append(t + "                     $1.00\n");
            }

            receipt.append("\nSub-total:                 $" + String.format("%.2f", subtotal) + "\n");
            receipt.append("Tax (7%):                  $" + String.format("%.2f", tax) + "\n");
            receipt.append("-----------------------------------------\n");
            receipt.append("Total:                     $" + String.format("%.2f", total) + "\n");
            receipt.append("=========================================\n");

            outputArea.setText(receipt.toString());
        }
    }

    private class ClearButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            crustGroup.clearSelection();
            sizeCombo.setSelectedIndex(0);

            topping1.setSelected(false);
            topping2.setSelected(false);
            topping3.setSelected(false);
            topping4.setSelected(false);
            topping5.setSelected(false);
            topping6.setSelected(false);

            outputArea.setText("");
        }
    }

    private class QuitButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int choice = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to quit?",
                    "Confirm Quit",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
}
