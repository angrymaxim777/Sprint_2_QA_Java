import model.Food;
import model.Apple;
import model.constants.Colour;
import model.Meat;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100); // Мясо в количестве 5 кг по цене 100 рублей за кг
        Apple redApple = new Apple(10, 50, Colour.RED); // Яблоки красные в количестве 10 кг по цене 50 рублей
        Apple greenApple = new Apple(8, 60, Colour.GREEN); // Яблоки зелёные в количестве 8 кг по цене 60 рублей

        Food[] products = {meat, redApple, greenApple}; // Массив продуктов типа Food
        ShoppingCart cart = new ShoppingCart(products); // Создание корзины продуктов

        // Вывод результатов в консоль
        System.out.println("Общая сумма товаров без скидки " + cart.getTotalPriceWithoutDiscount());
        System.out.println("Общая сумма товаров со скидкой " + cart.getTotalPriceWithDiscount());
        System.out.println("Сумма всех вегетарианских продуктов без скидки " + cart.getTotalPriceOnlyVegetarianWithoutDiscount());
    }
}
