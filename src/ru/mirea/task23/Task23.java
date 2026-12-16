package ru.mirea.task23;

public final class Task23 {
    public static void main(String[] args) {
        String input = args.length == 0 ? "1000000*x*x*x*x*x/(x-1)" : String.join(" ", args);
        try {
            TripleExpression expression = new ExpressionParser().parse(input);
            System.out.println("x\tf");
            for (int x = 0; x <= 10; x++) {
                try {
                    System.out.println(x + "\t" + expression.evaluate(x, 0, 0));
                } catch (ArithmeticException e) {
                    String error = "division by zero".equals(e.getMessage()) ? "division by zero" : "overflow";
                    System.out.println(x + "\t" + error);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (StackOverflowError e) {
            System.out.println("Слишком глубокая вложенность выражения");
        }
    }
}
