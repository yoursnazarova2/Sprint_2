package ru.yandex.praktikum.service;

import ru.yandex.praktikum.model.Food;

public class ShoppingCart {
    Food[] goods = new Food[3];

    public ShoppingCart(Food[] goods) {
            this.goods = goods;
        }

    // общая сумма товаров в корзине без скидки:
    public double sumWithoutDiscount(Food[] goods) {
        double total = 0;
        for (int i=0; i < goods.length; i++)
        {
            total += goods[i].getTotalPrice();}
        return total;
    }

    // общая сумма товаров в корзине со скидкой:
    public double sumWithDiscount(Food[] goods) {
        double total = 0;
        for (int i=0; i < goods.length; i++) {
            total += goods[i].getTotalPrice()*(1-goods[i].getDiscount());
        }
        return total;
    }

    // общая сумма вегетерианских товаров в корзине без скидки:
    public double sumVegetarian(Food[] goods) {
        double total = 0;
        for (int i=0; i < goods.length; i++) {
        if (goods[i].getIsVegetarian())
        {
            total += goods[i].getTotalPrice();
        }}
        return total;
        }
}
