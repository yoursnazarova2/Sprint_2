import ru.yandex.praktikum.model.Apple;
import ru.yandex.praktikum.model.Meat;
import ru.yandex.praktikum.model.Food;
import ru.yandex.praktikum.service.ShoppingCart;

import static ru.yandex.praktikum.model.constants.Colour.GREEN;
import static ru.yandex.praktikum.model.constants.Colour.RED;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100, false);
        Apple redApple = new Apple(10, 50, true, RED);
        Apple greenApple = new Apple(8, 60, true, GREEN);
        Food[] goods = {meat, redApple, greenApple};
        ShoppingCart shoppingCart = new ShoppingCart(goods);

        System.out.println("Общая сумма товаров без скидки: " + shoppingCart.sumWithoutDiscount(goods));
        System.out.println("Общая сумма товаров со скидкой: " + shoppingCart.sumWithDiscount(goods));
        System.out.println("Общая сумма вегетерианских товаров: " + shoppingCart.sumVegetarian(goods));
    }
}