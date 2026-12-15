package ru.edu.pr01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class Main {
    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);
        var rows = Files.readAllLines(file);
        for (int i = 1; i < rows.size(); i++) {
            try {
                printOrder(rows.get(i));
            } catch (NumberFormatException e) {
                System.out.printf("Строка %d. Проверьте формат чисел.%n", i + 1);
            } catch (IllegalArgumentException e) {
                System.out.printf("Строка %d. %s%n", i + 1, e.getMessage());
            }
        }
    }

    private static void printOrder(String row) {
        String[] fields = row.split(";", -1);
        if (fields.length != 3) {
            throw new IllegalArgumentException("Нужны количество, цена и процент скидки.");
        }

        int quantity = Integer.parseInt(fields[0].strip());
        double price = Double.parseDouble(fields[1]);
        double percent = Double.parseDouble(fields[2]);
        double base = OrderCalculator.calculateBase(quantity, price);
        double net = OrderCalculator.applyDiscount(base, percent);
        double vat = OrderCalculator.calculateVat(net, OrderCalculator.VAT_RATE);

        System.out.printf(Locale.US, "Сумма %.2f руб., скидка %.2f руб., НДС %.2f руб., к оплате %.2f руб.%n",
                base, base - net, vat, OrderCalculator.totalWithVat(net, vat));
    }
}
