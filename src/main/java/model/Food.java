package model;

public abstract class Food {
    protected final int amount; // Кол-во продукта в килограммах
    protected final double price; // Цена за единицу
    protected final boolean isVegetarian; // Флаг, который показывает, вегетарианский ли продукт

    // Конструктор
    protected Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public int getAmount() {
        return amount;
    }

    public double getPrice() {
        return price;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }
}
