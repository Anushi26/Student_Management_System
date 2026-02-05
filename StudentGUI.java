import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

class Student implements Serializable {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Marks: " + marks;
    }
}

public class StudentGUI extends JFrame implements ActionListener {

    JTextField idField, nameField, marksField;
    JTextArea displayArea;
    JButton addBtn, viewBtn, searchBtn, deleteBtn;

    static ArrayList<Student> list = new ArrayList<>();
    static final String FILE = "students.dat";

    StudentGUI() {
        setTitle("Student Management System");
        setSize(500, 400);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("ID:"));
        idField = new JTextField(10);
        add(idField);

        add(new JLabel("Name:"));
        nameField = new JTextField(10);
        add(nameField);

        add(new JLabel("Marks:"));
        marksField = new JTextField(10);
        add(marksField);

        addBtn = new JButton("Add");
        viewBtn = new JButton("View");
        searchBtn = new JButton("Search");
        deleteBtn = new JButton("Delete");

        add(addBtn);
        add(viewBtn);
        add(searchBtn);
        add(deleteBtn);

        displayArea = new JTextArea(10, 40);
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea));

        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        loadFromFile();
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int id = idField.getText().isEmpty() ? -1 : Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int marks = marksField.getText().isEmpty() ? -1 : Integer.parseInt(marksField.getText());

            if (e.getSource() == addBtn) {
                list.add(new Student(id, name, marks));
                displayArea.setText("Student Added!\n");
            }

            if (e.getSource() == viewBtn) {
                displayArea.setText("");
                for (Student s : list)
                    displayArea.append(s + "\n");
            }

            if (e.getSource() == searchBtn) {
                for (Student s : list) {
                    if (s.id == id) {
                        displayArea.setText("Found:\n" + s);
                        return;
                    }
                }
                displayArea.setText("Student Not Found");
            }

            if (e.getSource() == deleteBtn) {
                list.removeIf(s -> s.id == id);
                displayArea.setText("Student Deleted");
            }

            saveToFile();

        } catch (Exception ex) {
            displayArea.setText("Invalid Input!");
        }
    }

    static void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(list);
        } catch (Exception ignored) {}
    }

    @SuppressWarnings("unchecked")
    static void loadFromFile() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE))) {
            list = (ArrayList<Student>) ois.readObject();
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) {
        new StudentGUI();
    }
}
