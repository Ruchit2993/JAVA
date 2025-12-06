import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentGradeAnalyzer extends JFrame {
    private JTextField studentIDField, studentNameField, sectionField, physicsField, chemistryField, mathsField, englishField, totalMarksField, percentageField, gradeField;
    private JButton calculateButton, clearButton, exitButton;

    public StudentGradeAnalyzer() {
        // Frame settings
        setTitle("Student Grade Analyzer");
        setSize(600, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Background color
        getContentPane().setBackground(new Color(230, 240, 255));

        // School Name Label
        JLabel schoolLabel = new JLabel("ABC International Public School, Gujarat", JLabel.CENTER);
        schoolLabel.setBounds(50, 10, 500, 30);
        schoolLabel.setFont(new Font("Arial", Font.BOLD, 20));
        schoolLabel.setForeground(new Color(0, 102, 204));
        add(schoolLabel);

        // Labels and Fields
        JLabel studentIDLabel = new JLabel("Student ID:");
        studentIDLabel.setBounds(50, 50, 100, 25);
        studentIDLabel.setForeground(new Color(0, 51, 102));
        add(studentIDLabel);

        studentIDField = new JTextField();
        studentIDField.setBounds(200, 50, 150, 25);
        add(studentIDField);

        JLabel studentNameLabel = new JLabel("Student Name:");
        studentNameLabel.setBounds(50, 90, 100, 25);
        studentNameLabel.setForeground(new Color(0, 51, 102));
        add(studentNameLabel);

        studentNameField = new JTextField();
        studentNameField.setBounds(200, 90, 150, 25);
        add(studentNameField);

        JLabel sectionLabel = new JLabel("Section:");
        sectionLabel.setBounds(50, 130, 100, 25);
        sectionLabel.setForeground(new Color(0, 51, 102));
        add(sectionLabel);

        sectionField = new JTextField();
        sectionField.setBounds(200, 130, 150, 25);
        add(sectionField);

        JLabel physicsLabel = new JLabel("Physics Marks:");
        physicsLabel.setBounds(50, 170, 100, 25);
        physicsLabel.setForeground(new Color(0, 51, 102));
        add(physicsLabel);

        physicsField = new JTextField();
        physicsField.setBounds(200, 170, 150, 25);
        add(physicsField);

        JLabel chemistryLabel = new JLabel("Chemistry Marks:");
        chemistryLabel.setBounds(50, 210, 120, 25);
        chemistryLabel.setForeground(new Color(0, 51, 102));
        add(chemistryLabel);

        chemistryField = new JTextField();
        chemistryField.setBounds(200, 210, 150, 25);
        add(chemistryField);

        JLabel mathsLabel = new JLabel("Maths Marks:");
        mathsLabel.setBounds(50, 250, 100, 25);
        mathsLabel.setForeground(new Color(0, 51, 102));
        add(mathsLabel);

        mathsField = new JTextField();
        mathsField.setBounds(200, 250, 150, 25);
        add(mathsField);

        JLabel englishLabel = new JLabel("English Marks:");
        englishLabel.setBounds(50, 290, 100, 25);
        englishLabel.setForeground(new Color(0, 51, 102));
        add(englishLabel);

        englishField = new JTextField();
        englishField.setBounds(200, 290, 150, 25);
        add(englishField);

        JLabel totalMarksLabel = new JLabel("Total Marks:");
        totalMarksLabel.setBounds(50, 330, 100, 25);
        totalMarksLabel.setForeground(new Color(0, 51, 102));
        add(totalMarksLabel);

        totalMarksField = new JTextField();
        totalMarksField.setBounds(200, 330, 150, 25);
        totalMarksField.setEditable(false);
        add(totalMarksField);

        JLabel percentageLabel = new JLabel("Percentage:");
        percentageLabel.setBounds(50, 370, 100, 25);
        percentageLabel.setForeground(new Color(0, 51, 102));
        add(percentageLabel);

        percentageField = new JTextField();
        percentageField.setBounds(200, 370, 150, 25);
        percentageField.setEditable(false);
        add(percentageField);

        JLabel gradeLabel = new JLabel("Grade:");
        gradeLabel.setBounds(50, 410, 100, 25);
        gradeLabel.setForeground(new Color(0, 51, 102));
        add(gradeLabel);

        gradeField = new JTextField();
        gradeField.setBounds(200, 410, 150, 25);
        gradeField.setEditable(false);
        add(gradeField);

        // Buttons
        calculateButton = new JButton("Calculate");
        calculateButton.setBounds(400, 170, 120, 30);
        calculateButton.setBackground(new Color(102, 178, 255));
        calculateButton.setForeground(Color.WHITE);
        add(calculateButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(400, 220, 120, 30);
        clearButton.setBackground(new Color(102, 178, 255));
        clearButton.setForeground(Color.WHITE);
        add(clearButton);

        exitButton = new JButton("Exit");
        exitButton.setBounds(400, 270, 120, 30);
        exitButton.setBackground(new Color(102, 178, 255));
        exitButton.setForeground(Color.WHITE);
        add(exitButton);

        // Add action listeners
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateGrade();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private void calculateGrade() {
        try {
            // Fetch marks
            int physics = Integer.parseInt(physicsField.getText());
            int chemistry = Integer.parseInt(chemistryField.getText());
            int maths = Integer.parseInt(mathsField.getText());
            int english = Integer.parseInt(englishField.getText());

            // Calculate total, percentage, and grade
            int totalMarks = physics + chemistry + maths + english;
            double percentage = (totalMarks / 4.0);

            String grade;
            if (percentage >= 90) {
                grade = "A+";
            } else if (percentage >= 80) {
                grade = "A";
            } else if (percentage >= 70) {
                grade = "B";
            } else if (percentage >= 60) {
                grade = "C";
            } else if (percentage >= 50) {
                grade = "D";
            } else {
                grade = "F";
            }

            // Display results
            totalMarksField.setText(String.valueOf(totalMarks));
            percentageField.setText(String.format("%.2f", percentage));
            gradeField.setText(grade);

            // Message dialog
            JOptionPane.showMessageDialog(this, "Hello, " + studentNameField.getText() + " of class " + sectionField.getText() +
                    ". \nYour Grade is: " + grade);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid marks!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        studentIDField.setText("");
        studentNameField.setText("");
        sectionField.setText("");
        physicsField.setText("");
        chemistryField.setText("");
        mathsField.setText("");
        englishField.setText("");
        totalMarksField.setText("");
        percentageField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {
        new StudentGradeAnalyzer();
    }
}