package ru.mirea.task22;

import javax.swing.SwingUtilities;

public final class Task22 {
    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();
        if (args.length > 0) {
            try {
                System.out.println(calculator.calculate(String.join(" ", args)));
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println(e.getMessage());
            }
            return;
        }
        SwingUtilities.invokeLater(() -> {
            CalculatorView view = new CalculatorView();
            new CalculatorController(calculator, view);
            view.open();
        });
    }
}
