import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
// holds one student's info
class StudentData {
	String name;
	int marks;

	StudentData(String name, int marks) {
		this.name  = name;
		this.marks = marks;
	}
}

public class StudentResultAnalyzer extends JFrame implements ActionListener {

	JTextField nameField, marksField;
	JButton addButton, statsButton, clearButton;
	JTextArea displayArea;

	ArrayList<StudentData> students = new ArrayList<>();

	StudentResultAnalyzer() {
		setTitle("Student Result Analyzer");
		setSize(520, 520);
		setLayout(new FlowLayout(FlowLayout.LEFT, 10, 8));
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false); // looks cleaner this way

		// input row
		add(new JLabel("Name:"));
		nameField = new JTextField(18);
		add(nameField);

		add(new JLabel("Marks:"));
		marksField = new JTextField(6);
		add(marksField);

		// buttons
		addButton   = new JButton("Add");
		statsButton = new JButton("Statistics");
		clearButton = new JButton("Clear");
		add(addButton);
		add(statsButton);
		add(clearButton);

		// output area - made it non-editable so user cant mess with it
		displayArea = new JTextArea(22, 43);
		displayArea.setEditable(false);
		displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		add(new JScrollPane(displayArea));

		initListeners();

		// listener setup is deferred until after construction
	}

	private void initListeners() {
		addButton.addActionListener(this);
		statsButton.addActionListener(this);
		clearButton.addActionListener(this);
	}

        @Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == addButton) {
			String name = nameField.getText().trim();

			if (name.isEmpty()) {
				displayArea.append("Please enter a name.\n");
				return;
			}

			// parseInt crashes if field is empty/wrong so wrapping it
			try {
				int marks = Integer.parseInt(marksField.getText().trim());

				if (marks < 0 || marks > 100) {
					displayArea.append("Marks should be between 0 and 100.\n");
					return;
				}

				students.add(new StudentData(name, marks));
				displayArea.append("Added: " + name + "  [" + marks + "/100]  Grade: " + getGrade(marks) + "\n");

				nameField.setText("");
				marksField.setText("");
				nameField.requestFocus(); // jump back to name field for next entry

			} catch (NumberFormatException ex) {
				displayArea.append("Enter a valid number for marks.\n");
			}
		}

		else if (e.getSource() == statsButton) {
			if (students.isEmpty()) {
				displayArea.append("\nNo students added yet!\n");
				return;
			}

			int total   = 0;
			int high    = students.get(0).marks;
			int low     = students.get(0).marks;
			String topName = students.get(0).name;

			for (StudentData s : students) {
				total += s.marks;
				if (s.marks > high) { high = s.marks; topName = s.name; }
				if (s.marks < low)    low  = s.marks;
			}

			double avg = (double) total / students.size();

			displayArea.append("\n-------- Statistics --------\n");
			displayArea.append(String.format("Average : %.1f\n", avg));
			displayArea.append("Highest : " + high + " (" + topName + ")\n");
			displayArea.append("Lowest  : " + low  + "\n");
			displayArea.append("Total   : " + students.size() + " students\n");
			displayArea.append("----------------------------\n");
		}

		
		else if (e.getSource() == clearButton) {
			students.clear();
			displayArea.setText("");
		}
	}

	// returns letter grade for a given mark
	String getGrade(int m) {
		if (m >= 90) return "A+";
		if (m >= 80) return "A";
		if (m >= 70) return "B";
		if (m >= 60) return "C";
		if (m >= 50) return "D";
		return "F";
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new StudentResultAnalyzer().setVisible(true));
	}
}