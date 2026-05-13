import javax.swing.*;

public class MyTransactionForm extends JFrame {

    public MyTransactionForm(String username) {
        setTitle("My Transactions");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        StringBuilder history = new StringBuilder();

        for (Transaction t : TransactionManager.transactions) {
            if (t.username.equals(username)) {
                history.append(t.bookTitle)
                       .append(" - ")
                       .append(t.action)
                       .append(" (")
                       .append(t.status)
                       .append(")\n");
            }
        }

        if (history.length() == 0) {
            area.setText("No transactions yet.");
        } else {
            area.setText(history.toString());
        }

        add(new JScrollPane(area));
    }
}