package com.example.foodorder;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

class OrderStore {
    static final Dish[] DISHES = {
            new Dish("宫保鸡丁", "经典川味，下饭首选", 22.0),
            new Dish("鱼香肉丝", "酸甜微辣，家常热菜", 20.0),
            new Dish("番茄炒蛋", "清爽家常，适合简餐", 14.0),
            new Dish("红烧牛肉饭", "牛肉配米饭，套餐", 28.0),
            new Dish("香菇青菜", "清淡素菜", 12.0),
            new Dish("紫菜蛋花汤", "配餐汤品", 8.0)
    };

    static final Map<String, Integer> CART = new LinkedHashMap<>();
    static final List<String> ORDERS = new ArrayList<>();

    static void addToCart(Dish dish) {
        Integer count = CART.get(dish.name);
        CART.put(dish.name, count == null ? 1 : count + 1);
    }

    static double priceOf(String name) {
        for (Dish dish : DISHES) {
            if (dish.name.equals(name)) {
                return dish.price;
            }
        }
        return 0;
    }

    static int cartCount() {
        int total = 0;
        for (Integer count : CART.values()) {
            total += count;
        }
        return total;
    }

    static double cartTotal() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : CART.entrySet()) {
            total += priceOf(entry.getKey()) * entry.getValue();
        }
        return total;
    }

    static void submitOrder() {
        if (CART.isEmpty()) {
            return;
        }
        StringBuilder builder = new StringBuilder();
        builder.append(new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date()));
        builder.append("  合计￥").append(cartTotal()).append("\n");
        for (Map.Entry<String, Integer> entry : CART.entrySet()) {
            builder.append(entry.getKey()).append(" ×").append(entry.getValue()).append("  ");
        }
        ORDERS.add(0, builder.toString());
        CART.clear();
    }

    static class Dish {
        final String name;
        final String desc;
        final double price;

        Dish(String name, String desc, double price) {
            this.name = name;
            this.desc = desc;
            this.price = price;
        }
    }
}
