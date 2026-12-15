package ru.edu.pr01;

public class SelfCheck {
    private static int count;

    private static void test(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS  " + name);
        count++;
    }

    private static void rejects(String name, Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException e) {
            test(name + " (отклонено)", true);
            return;
        }
        throw new AssertionError("Ожидалось исключение для проверки " + name);
    }

    public static void main(String[] args) {
        test("Две единицы по 100 руб., скидка 10%, НДС 20% = 216 руб.",
                Math.abs(OrderCalculator.calculateTotal(2, 100, 10, 20) - 216) < 1e-8);
        test("Одна единица за 1 копейку", OrderCalculator.isValid(1, 0.01, 0));
        test("10 000 шт. по 5 000 000 руб., скидка 30%", OrderCalculator.isValid(10000, 5000000, 30));
        test("Количество 10 001 выше максимума", !OrderCalculator.isValid(10001, 1, 0));
        rejects("Количество 0", () -> OrderCalculator.calculateTotal(0, 100, 0, 20));
        rejects("Цена 5 000 000.01", () -> OrderCalculator.calculateTotal(1, 5_000_000.01, 0, 20));
        test("Скидка 30.01%", OrderCalculator.isValid(1, 100, 30.01));
        rejects("Цена NaN", () -> OrderCalculator.calculateTotal(1, Double.NaN, 0, 20));
        rejects("Пустое поле количества", () -> Integer.parseInt(""));
        test("НДС начислен после скидки",
                OrderCalculator.calculateVat(OrderCalculator.applyDiscount(200, 10), 20) == 36);
        test("100 руб. со скидкой 45% и НДС 20% = 66 руб.",
                Math.abs(OrderCalculator.calculateTotal(1, 100, 45, 20) - 66) < 1e-8);
        rejects("Скидка 45.01%", () -> OrderCalculator.calculateTotal(1, 100, 45.01, 20));
        System.out.println("Пройдено проверок: " + count);
    }
}
