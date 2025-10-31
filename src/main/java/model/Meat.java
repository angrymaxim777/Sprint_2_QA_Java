package model;

public class Meat extends Food {

    public Meat(int amount, double price) {
        super(amount, price, false); // Кол-во в кг, цена, не вегетарианское
    }
}

