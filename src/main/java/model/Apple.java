package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food implements Discountable {
    private final String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true); // Кол-во в кг, цена, вегетарианское
        this.colour = colour;
    }

    public String getColour() {
        return colour;
    }

    // Метод, который возвращает размер скидки за красные яблоки
    @Override
    public double getDiscount() {
        if(Colour.RED.equals(colour)) {
            return Discount.DISCOUNT_FOR_RED_APPLE; // Возвращается скидка в 60% за красные яблоки
        }
        return 0.0; // Если яблоки не красные, то скидки нет
    }
}
