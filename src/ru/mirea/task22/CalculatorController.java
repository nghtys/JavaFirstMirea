package ru.mirea.task22;

public final class CalculatorController {
    private final RpnCalculator calculator;
    private final CalculatorView view;

    public CalculatorController(RpnCalculator calculator, CalculatorView view) {
        this.calculator = calculator;
        this.view = view;
        view.onInput(event -> process(event.getActionCommand()));
    }

    private void process(String key) {
        String input = view.getExpression();
        switch (key) {
            case "=" -> {
                try {
                    view.showResult("Результат: " + calculator.calculate(input));
                } catch (IllegalArgumentException | ArithmeticException e) {
                    view.showResult(e.getMessage());
                }
            }
            case "C" -> view.setExpression("");
            case "←" -> view.setExpression(input.substring(0, Math.max(0, input.length() - 1)));
            case "Пробел" -> view.setExpression(input + " ");
            case "±" -> {
                int start = input.lastIndexOf(' ') + 1;
                String number = input.substring(start);
                String changed = number.startsWith("-") ? number.substring(1) : "-" + number;
                view.setExpression(input.substring(0, start) + changed);
            }
            case "+", "-", "*", "/" -> view.setExpression(input.stripTrailing() + " " + key + " ");
            default -> view.setExpression(input + key);
        }
    }
}
