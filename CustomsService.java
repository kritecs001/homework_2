package ru.netology.service;

public class CustomsService{
    public static int calculateCustoms(int price, int weight){
        final int duty = (price / 100) + 100 * weight;
        return duty;
    }
}
