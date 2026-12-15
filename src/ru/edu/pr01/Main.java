package ru.edu.pr01;

import java.nio.file.*;
import java.util.*;
import java.time.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length == 0 ? "data/sample.csv" : args[0]);

        int lineNumber = 0;
        for (String line : Files.readAllLines(file)) {
            lineNumber++;
            if (lineNumber == 1) continue;
            try {
                String[] x = line.split(";", -1);
                if (x.length != 3) throw new IllegalArgumentException("Число полей должно быть равно 3");
                int q = Integer.parseInt(x[0]);
                double p = Double.parseDouble(x[1]), discount = Double.parseDouble(x[2]);
                double vat = OrderCalculator.VAT_RATE;
                double total = OrderCalculator.calculateTotal(q, p, discount, vat);
                double base = OrderCalculator.calculateBase(q, p);
                double net = OrderCalculator.applyDiscount(base, discount);
                System.out.printf(Locale.US, "База %.2f ₽, скидка %.2f ₽, НДС %.2f ₽, итог %.2f ₽%n",
                        base, base - net, OrderCalculator.calculateVat(net, vat), total);
            } catch (IllegalArgumentException | IllegalStateException | DateTimeException ex) {
                System.out.println("Строка " + lineNumber + " — " + ex.getMessage());
            }
        }

    }
}
