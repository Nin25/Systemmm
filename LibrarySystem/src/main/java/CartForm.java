import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CartForm extends JFrame {

    private User currentUser;
    private JTable table;

    public CartForm(User user) {
        this.currentUser = user;

        setTitle("Cart");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        table = new JTable(new DefaultTableModel(
            new Object[]{"ISBN", "Title", "Author", "Status"}, 0
        ));

        loadCart();

        JScrollPane scrollPane = new JScrollPane(table);

        JButton backBtn = new JButton("Back to Dashboard");
        backBtn.addActionListener(e -> {
            new UserDashboard(currentUser).setVisible(true);
            dispose();
        });

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.addActionListener(e -> {
            if (Cart.cartItems.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cart is empty!");
            } else {
                JOptionPane.showMessageDialog(this, "Order placed!");
                Cart.cartItems.clear();
                loadCart();
            }
        });

        JPanel panel = new JPanel();
        panel.add(backBtn);
        panel.add(checkoutBtn);

        add(scrollPane, "Center");
        add(panel, "South");
    }

    private void loadCart() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        for (Books b : Cart.cartItems) {
            model.addRow(new Object[]{
                b.getIsbn(),
                b.getTitle(),
                b.getAuthor(),
                b.getStatus()
            });
        }
    }
    
}