package ru.mirea.task22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public final class CalculatorView {
    private final JFrame frame = new JFrame("RPN-калькулятор");
    private final JTextField input = new JTextField(20);
    private final JLabel result = new JLabel(" ");
    private final JPanel keys = new JPanel(new GridLayout(5, 4, 5, 5));

    public CalculatorView() {
        JPanel panel = new JPanel(new BorderLayout(5, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JPanel display = new JPanel(new GridLayout(3, 1, 0, 4));
        display.add(new JLabel("Разделяйте числа пробелом. Пример: 12 3 + 2 *"));
        input.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 20));
        display.add(input);
        display.add(result);
        panel.add(display, BorderLayout.NORTH);

        String[] labels = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-",
                "0", ".", "Пробел", "+", "C", "←", "±", "="};
        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFocusable(false);
            keys.add(button);
        }
        keys.setPreferredSize(new Dimension(340, 215));
        panel.add(keys, BorderLayout.CENTER);
        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setMinimumSize(frame.getSize());
        frame.setLocationRelativeTo(null);
    }

    public void onInput(ActionListener listener) {
        input.setActionCommand("=");
        input.addActionListener(listener);
        for (Component key : keys.getComponents()) {
            ((JButton) key).addActionListener(listener);
        }
    }

    public String getExpression() {
        return input.getText();
    }

    public void setExpression(String expression) {
        input.setText(expression);
        result.setText(" ");
    }

    public void showResult(String text) {
        result.setText(text);
        result.setToolTipText(text);
    }

    public void open() {
        frame.setVisible(true);
        input.requestFocusInWindow();
    }
}
