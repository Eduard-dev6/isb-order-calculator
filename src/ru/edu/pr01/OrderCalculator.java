package ru.edu.pr01;

public class OrderCalculator {
    public static final double VAT_RATE = 20;
    public static final double MAX_DISCOUNT = 45;

    private static boolean validDiscount(double percent) {
        return percent >= 0 && percent <= MAX_DISCOUNT;
    }

    private static boolean validItem(int quantity, double price) {
        return quantity > 0 && quantity <= 10_000 && price > 0 && price <= 5_000_000;
    }

    public static boolean isValid(int quantity, double unitPrice, double discountPercent) {
        return validItem(quantity, unitPrice) && validDiscount(discountPercent);
    }

    public static double calculateBase(int quantity, double unitPrice) {
        if (!validItem(quantity, unitPrice)) {
            throw new IllegalArgumentException("Проверьте количество и цену товара.");
        }
        return quantity * unitPrice;
    }

    public static double applyDiscount(double base, double discountPercent) {
        if (!validDiscount(discountPercent)) {
            throw new IllegalArgumentException("Скидка должна быть от 0 до " + (int) MAX_DISCOUNT + "%.");
        }
        return base - base * discountPercent / 100;
    }

    public static double calculateVat(double discounted, double vatPercent) {
        if (!Double.isFinite(vatPercent) || vatPercent < 0) {
            throw new IllegalArgumentException("Некорректная ставка НДС.");
        }
        return discounted * vatPercent / 100;
    }

    static double totalWithVat(double net, double vat) {
        return net + vat;
    }

    public static double calculateTotal(int quantity, double unitPrice, double discountPercent, double vatPercent) {
        double base = calculateBase(quantity, unitPrice);
        double net = applyDiscount(base, discountPercent);
        return totalWithVat(net, calculateVat(net, vatPercent));
    }
}
