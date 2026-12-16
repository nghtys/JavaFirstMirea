package ru.mirea.task18;

public final class Exception2 {
    public void exceptionDemo(String value) {
        try {
            printQuotient(value);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: требуется целое число");
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: деление на ноль");
        }
    }

    public void demoWithGeneralCatch(String value) {
        try {
            printQuotient(value);
        } catch (Exception e) {
            // Если поставить этот catch первым, обработчики подклассов станут недостижимы.
            System.out.println("Общий обработчик: " + e.getClass().getSimpleName());
        }
    }

    public void demoWithFinally(String value) {
        try {
            exceptionDemo(value);
        } finally {
            System.out.println("finally: попытка обработки ввода завершена");
        }
    }

    private void printQuotient(String value) {
        int divisor = Integer.parseInt(value);
        System.out.println(2 / divisor);
    }
}
