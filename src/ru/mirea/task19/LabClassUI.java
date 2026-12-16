package ru.mirea.task19;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;

final class LabClassUI {
    private final LabClass labClass;
    private final DefaultTableModel rows = new DefaultTableModel(new String[]{"ФИО", "Средний балл"}, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTextField fullName = new JTextField(20);
    private final JLabel status = new JLabel(" ");

    LabClassUI(LabClass labClass) {
        this.labClass = labClass;
    }

    void show() {
        JFrame frame = new JFrame("Практическая работа № 19 — Студенты");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setContentPane(createPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    JPanel createPanel() {
        JLabel nameLabel = new JLabel("ФИО");
        nameLabel.setLabelFor(fullName);
        JButton search = new JButton("Найти");
        search.addActionListener(event -> findStudent());
        fullName.addActionListener(event -> findStudent());
        JButton showAll = new JButton("Показать всех");
        showAll.addActionListener(event -> showStudents(labClass.getStudents()));
        JButton sort = new JButton("По убыванию балла");
        sort.addActionListener(event -> {
            labClass.sortByGpa();
            showStudents(labClass.getStudents());
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEADING));
        controls.add(nameLabel);
        controls.add(fullName);
        controls.add(search);
        controls.add(showAll);
        controls.add(sort);

        JTable table = new JTable(rows);
        table.getColumnModel().getColumn(0).setPreferredWidth(360);
        table.setPreferredScrollableViewportSize(new Dimension(640, 180));

        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(controls, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(status, BorderLayout.SOUTH);
        showStudents(labClass.getStudents());
        return panel;
    }

    private void findStudent() {
        try {
            showStudents(labClass.findByName(fullName.getText()));
        } catch (EmptyStringException | StudentNotFoundException e) {
            rows.setRowCount(0);
            status.setText(e.getMessage());
        }
    }

    private void showStudents(List<StudentRecord> students) {
        rows.setRowCount(0);
        for (StudentRecord student : students) {
            rows.addRow(new Object[]{student.fullName(), student.gpa()});
        }
        status.setText("Записей: " + students.size());
    }
}
