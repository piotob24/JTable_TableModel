import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class ItemForm extends JFrame {

    private JTextField txtId, txtName, txtQty, txtCategory;
    private JTable table;
    private ItemTableModel model;
    private JLabel lblCount;

    public ItemForm() {
        setTitle("System Magazynowy");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 400);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Nazwa:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Ilość:"));
        txtQty = new JTextField();
        formPanel.add(txtQty);

        formPanel.add(new JLabel("Kategoria:"));
        txtCategory = new JTextField();
        formPanel.add(txtCategory);

        JButton btnAdd = new JButton("Dodaj");
        JButton btnDelete = new JButton("Usuń zaznaczone");

        formPanel.add(btnAdd);
        formPanel.add(btnDelete);

        add(formPanel, BorderLayout.WEST);

        model = new ItemTableModel();
        table = new JTable(model);

        table.setAutoCreateRowSorter(true);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                int modelRow = table.convertRowIndexToModel(row);
                Item item = model.getItem(modelRow);

                if (!isSelected) {
                    if (item.getQuantity() < 5) {
                        c.setBackground(Color.PINK);
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        lblCount = new JLabel("Liczba produktów: 0");
        lblCount.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(lblCount, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            try {
                int id;
                if (txtId.getText().isEmpty()) {
                    id = model.getRowCount() + 1;
                } else {
                    id = Integer.parseInt(txtId.getText());
                }

                String name = txtName.getText();
                int qty = Integer.parseInt(txtQty.getText());
                String cat = txtCategory.getText();

                if (name.isEmpty() || cat.isEmpty())
                    throw new Exception();

                model.addItem(new Item(id, name, qty, cat));

                lblCount.setText("Liczba produktów: " + model.getRowCount());

                txtId.setText("");
                txtName.setText("");
                txtQty.setText("");
                txtCategory.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID i Ilość muszą być liczbami!", "Błąd", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Uzupełnij wszystkie pola!", "Błąd", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow != -1) {
                int modelRow = table.convertRowIndexToModel(selectedRow);

                int confirm = JOptionPane.showConfirmDialog(this, "Czy na pewno chcesz usunąć?", "Potwierdzenie", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    model.removeItem(modelRow);
                    lblCount.setText("Liczba produktów: " + model.getRowCount());
                }

            } else {
                JOptionPane.showMessageDialog(this, "Wybierz wiersz do usunięcia!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ItemForm().setVisible(true));
    }
}