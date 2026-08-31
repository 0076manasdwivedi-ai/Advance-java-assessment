import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class StudentRegistrationForm extends JFrame {
    private final JTextField nameField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JRadioButton maleButton = new JRadioButton("Male", true);
    private final JRadioButton femaleButton = new JRadioButton("Female");
    private final JComboBox<String> courseBox = new JComboBox<>(new String[] {
            "Select Course", "BCA", "B.Tech", "MCA", "M.Tech", "BBA"
    });
    private final JTextArea detailsArea = new JTextArea(8, 30);

    public StudentRegistrationForm() {
        setTitle("Student Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 560);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel titleLabel = new JLabel("Student Registration", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(30, 75, 120));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 6, 8, 6);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        addField(formPanel, constraints, 0, "Student Name:", nameField);
        addField(formPanel, constraints, 1, "Email:", emailField);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        addField(formPanel, constraints, 2, "Gender:", genderPanel);
        addField(formPanel, constraints, 3, "Course:", courseBox);

        JButton submitButton = new JButton("Submit");
        submitButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        submitButton.addActionListener(event -> displayStudentDetails());
        constraints.gridx = 1;
        constraints.gridy = 4;
        constraints.weightx = 1;
        formPanel.add(submitButton, constraints);

        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setBorder(BorderFactory.createTitledBorder("Entered Student Details"));
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(new JScrollPane(detailsArea), BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void addField(JPanel panel, GridBagConstraints constraints, int row, String labelText, java.awt.Component component) {
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.weightx = 0;
        panel.add(new JLabel(labelText), constraints);
        constraints.gridx = 1;
        constraints.weightx = 1;
        panel.add(component, constraints);
    }

    private void displayStudentDetails() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String course = (String) courseBox.getSelectedItem();

        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter name and email.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if ("Select Course".equals(course)) {
            JOptionPane.showMessageDialog(this, "Please select a course.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String gender = maleButton.isSelected() ? "Male" : "Female";
        detailsArea.setText("Student Name: " + name
                + "\nEmail: " + email
                + "\nGender: " + gender
                + "\nCourse: " + course
                + "\n\nRegistration submitted successfully.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm().setVisible(true));
    }
}