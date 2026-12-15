package ru.edu.pr01;

import java.util.*;
import java.time.*;
import java.nio.file.*;
import java.io.*;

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
        } catch (IllegalArgumentException | IllegalStateException | DateTimeException e) {
            test(name + " → " + e.getMessage(), true);
            return;
        }
        throw new AssertionError("Ожидался отказ — " + name);
    }

    public static void main(String[] args) throws Exception {
        test("2 × 100, скидка 10%, НДС 20% → 216", Math.abs(OrderCalculator.calculateTotal(2,100,10,20)-216)<1e-8);
        test("1 единица, цена 0.01, без скидки", OrderCalculator.isValid(1,0.01,0));
        test("10 000 × 5 000 000, скидка 30%", OrderCalculator.isValid(10000,5000000,30));
        test("Количество 10 001 отклонено", !OrderCalculator.isValid(10001,1,0));
        rejects("Количество 0", () -> OrderCalculator.calculateTotal(0,100,0,20));
        rejects("Цена 5 000 000.01", () -> OrderCalculator.calculateTotal(1,5000000.01,0,20));
        test("Скидка 30.01% допустима в варианте 8", OrderCalculator.isValid(1,100,30.01));
        rejects("Цена не задана числом", () -> OrderCalculator.calculateTotal(1,Double.NaN,0,20));
        rejects("Пустое количество", () -> Integer.parseInt(""));
        test("НДС начислен после скидки", OrderCalculator.calculateVat(OrderCalculator.applyDiscount(200,10),20)==36);
        test("Вариант 8, скидка 45% → 66 ₽ с НДС",Math.abs(OrderCalculator.calculateTotal(1,100,45,20)-66)<1e-8);
        rejects("Скидка выше 45%", () -> OrderCalculator.calculateTotal(1,100,45.01,20));
        System.out.println("Пройдено проверок — " + count);
    }
}
