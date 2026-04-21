import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class StudentForm extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;

    private StudentTableModel model;
    private List<Student> studentList;

    public StudentForm() {
        studentList = new ArrayList<>();
        studentList.add(new Student("Janusz", "Kowalski", 3));
        studentList.add(new Student("Monika", "Nowak", 5));
        studentList.add(new Student("Jan", "Nowakowski", 4));

        model = new StudentTableModel(studentList);

        studentTable.setModel(model);

        setContentPane(mainPanel);
        setTitle("System Obsługi Studentów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentForm().setVisible(true);
        });
    }
}
