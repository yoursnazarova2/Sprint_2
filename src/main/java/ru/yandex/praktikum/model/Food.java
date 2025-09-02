package ru.yandex.praktikum.model;

public abstract class Food implements Discountable {
    protected int amount;
    protected double price;
    protected boolean isVegetarian;
    public Food (int foodAmount, double foodPrice, boolean foodIsVegetarian)
    {amount = foodAmount;
    price = foodPrice;
    isVegetarian = foodIsVegetarian;};

    public boolean getIsVegetarian() {return isVegetarian;}

    public double getTotalPrice() {return amount*price;}
    public double getDiscount() {return 0;}

}
