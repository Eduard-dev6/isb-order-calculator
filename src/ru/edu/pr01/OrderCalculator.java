package ru.edu.pr01;

public class OrderCalculator {
    public static final double VAT_RATE = 20;
    public static final double MAX_DISCOUNT = 45; // Вариант 8 заменяет базовый предел 30%.

    public static boolean isValid(int quantity, double unitPrice, double discountPercent) {
        return quantity > 0 && quantity <= 10_000 && unitPrice > 0 && unitPrice <= 5_000_000
                && discountPercent >= 0 && discountPercent <= MAX_DISCOUNT;
    }

    public static double calculateBase(int quantity, double unitPrice) {
        if (!isValid(quantity, unitPrice, 0)) throw new IllegalArgumentException("Недопустимое количество или цена");
        return quantity * unitPrice;
    }

    public static double applyDiscount(double base, double discountPercent) {
        if (!isValid(1, 1, discountPercent)) throw new IllegalArgumentException("Скидка вне диапазона");
        return base - base * discountPercent / 100;
    }

    public static double calculateVat(double discounted, double vatPercent) {
        if (!Double.isFinite(vatPercent) || vatPercent < 0) throw new IllegalArgumentException("Недопустимая ставка НДС");
        return discounted * vatPercent / 100;
    }

    public static double calculateTotal(int quantity, double unitPrice, double discountPercent, double vatPercent) {
        double net = applyDiscount(calculateBase(quantity, unitPrice), discountPercent);
        return net + calculateVat(net, vatPercent);
    }
}
