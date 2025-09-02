package ru.yandex.praktikum.model;

public class Meat extends Food implements Discountable {

    public Meat (int amount, double price, boolean isVegetarian) {
        super(amount, price, isVegetarian);
        this.amount = amount;
        this.price = price;
        this.isVegetarian = false;
    }
    @Override
    public double getDiscount() {return 0;}
}
