package service;

import model.Discountable;
import model.Food;

public class ShoppingCart {
    private Food[] products; // Массив объектов типа Food; products - переменная, в которой хранятся продукты

    // Конструктор корзины для массива продуктов из main
    public ShoppingCart(Food[] products) {
        this.products = products;
    }

    // Получить общую сумму продуктов в корзине без скидки
    public double getTotalPriceWithoutDiscount() {
        double total = 0.0; // Переменная, в которую будет идти стоимость за продукты
        for (int i = 0; i < products.length; i++) { // Цикл проходится по всем продуктам из массива
            total += products[i].getAmount() * products[i].getPrice(); // Кол-во на цену за ед. записываем в стоимость корзины
        }
        return total; // Возвращается итоговая стоимость корзины
    }

    // Получить общую сумму продуктов в корзине со скидкой
    public double getTotalPriceWithDiscount() {
        double total = 0.0; // Переменная, в которую будет идти стоимость за продукты
        for (int i = 0; i < products.length; i++) { // Цикл проходится по всем продуктам из массива
            double price = products[i].getAmount() * products[i].getPrice(); // Стоимость продуктов в корзине без скидки

            if (products[i] instanceof Discountable) { // Проверка на наличие скидки у продукта
                Discountable discountProduct = (Discountable) products[i];
                double discount = discountProduct.getDiscount();
                price = price * (100 - discount) / 100; // Применение скидки
            }
            total += price; // Цена со скидкой
        }
        return total; // Возвращается итоговая стоимость корзины с учетом скидки
    }

    // Получить общую сумму всех вегетарианских продуктов в корзине без скидки
    public double getTotalPriceOnlyVegetarianWithoutDiscount() {
        double total = 0.0; // Переменная, в которую будет идти стоимость за продукты
        for (int i = 0; i < products.length; i++) { // Цикл проходится по всем продуктам из массива
            if (products[i].isVegetarian()) { // Проверяется, является ли продукт вегетарианским
                total += products[i].getAmount() * products[i].getPrice(); // Кол-во на цену за ед. записываем в стоимость корзины
            }
        }
        return total; // Возвращается итоговая стоимость корзины
    }
}



