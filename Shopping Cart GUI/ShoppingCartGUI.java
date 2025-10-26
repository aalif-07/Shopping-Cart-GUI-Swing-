import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShoppingCartGUI extends JFrame {
    private JTextField itemNameField;
    private JTextField itemPriceField;
    private JTable cartTable;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;

    public ShoppingCartGUI() {
        setTitle("Shopping Cart");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    SwingUtilities.updateComponentTreeUI(this);
                    break;
                }
            }
        } catch (Exception ignored) {}


        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(58, 123, 213));
        JLabel headerLabel = new JLabel("🛒 Shopping Cart");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);


        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Item"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Item Name:");
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(nameLabel, gbc);

        itemNameField = new JTextField();
        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2;
        inputPanel.add(itemNameField, gbc);

        JLabel priceLabel = new JLabel("Item Price:");
        priceLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        inputPanel.add(priceLabel, gbc);

        itemPriceField = new JTextField();
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2;
        inputPanel.add(itemPriceField, gbc);

        JButton addButton = new JButton("Add Item");
        addButton.setBackground(new Color(58, 123, 213));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        addButton.addActionListener(new AddItemListener());
        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 1;
        inputPanel.add(addButton, gbc);

        JButton removeButton = new JButton("Remove Selected");
        removeButton.setBackground(new Color(220, 53, 69));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        removeButton.addActionListener(new RemoveItemListener());
        gbc.gridx = 2; gbc.gridy = 2;
        inputPanel.add(removeButton, gbc);

        String[] columns = {"Item Name", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        cartTable = new JTable(tableModel);
        cartTable.setRowHeight(25);
        cartTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cartTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        cartTable.setSelectionBackground(new Color(58, 123, 213));
        cartTable.setSelectionForeground(Color.WHITE);

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        cartTable.getColumnModel().getColumn(1).setCellRenderer(rightRenderer);

        JScrollPane scrollPane = new JScrollPane(cartTable);

        totalLabel = new JLabel("Total: ₹0.00");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        totalLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        totalLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        setLayout(new BorderLayout(10, 10));
        add(headerPanel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        add(totalLabel, BorderLayout.SOUTH);
    }

    private class AddItemListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = itemNameField.getText().trim();
            String priceText = itemPriceField.getText().trim();
            if (name.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(ShoppingCartGUI.this,
                        "Please enter both name and price.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                double price = Double.parseDouble(priceText);
                tableModel.addRow(new Object[]{name, price});
                updateTotal();
                itemNameField.setText("");
                itemPriceField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(ShoppingCartGUI.this,
                        "Price must be a number.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class RemoveItemListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int[] selectedRows = cartTable.getSelectedRows();
            if (selectedRows.length == 0) {
                JOptionPane.showMessageDialog(ShoppingCartGUI.this,
                        "Select at least one item to remove.",
                        "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                tableModel.removeRow(selectedRows[i]);
            }
            updateTotal();
        }
    }

    private void updateTotal() {
        double total = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            total += (double) tableModel.getValueAt(i, 1);
        }
        totalLabel.setText(String.format("Total: ₹%.2f", total));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ShoppingCartGUI().setVisible(true);
        });
    }
}
