package ru.yandex.praktikum.model;

import ru.yandex.praktikum.model.constants.Colour;
import ru.yandex.praktikum.model.constants.Discount;

public class Apple extends Food implements Discountable {
    protected String colour;

    public Apple(int amount, double price, boolean isVegetarian, String colour) {
        super(amount, price, isVegetarian);
        this.amount = amount;
        this.price = price;
        this.isVegetarian = true;
        this.colour = colour;
    }

    public String getColour() {return colour;}

    @Override
    public double getDiscount() {
        if (getColour() == Colour.RED) {
            return Discount.RED_APPLE_DISCOUNT;
        }
        return 0;
    }
}
