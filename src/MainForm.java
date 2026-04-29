import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainForm extends JFrame {

    private JTable table1;
    private JButton addButton;
    private BookDAO dao = new BookDAO();
    private JButton button1;

    public MainForm() {
        setTitle("Książki");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        table1 = new JTable();
        table1.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"Tytuł", "Autor", "Rok"}
        ));

        JScrollPane scrollPane = new JScrollPane(table1);
        add(scrollPane, BorderLayout.CENTER);

        addButton = new JButton("Dodaj testową książkę");
        add(addButton, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            Book book = new Book("Cyberpunk 2077", "Rafał Kosik", 2020);
            dao.addBook(book);
            refreshTable();
        });
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        model.setRowCount(0);

        for (Book b : dao.getAll()) {
            model.addRow(new Object[]{
                    b.getTitle(),
                    b.getAuthor(),
                    b.getYear()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainForm().setVisible(true);
        });
    }
}