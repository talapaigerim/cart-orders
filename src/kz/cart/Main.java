package kz.cart;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Cart cart = new Cart();

        cart.addOrder(new Order("Ноутбук", Category.ELECTRONICS, 400000));
        cart.addOrder(new Order("Планшет", Category.ELECTRONICS, 200000));


        cart.addOrder(new Order("Брюки", Category.CLOTHES, 5000));


        cart.addOrder(new Order("Крем", Category.COSMETICS, 3000));
        cart.addOrder(new Order("Шампунь", Category.COSMETICS, 1800));


        cart.addOrder(new Order("Маленький принц", Category.BOOKS, 4000));


        cart.addOrder(new Order("Сумка", Category.ACCESSORIES, 18000));
        cart.addOrder(new Order("Ремень", Category.ACCESSORIES, 6500));


        List<Order> expensive = cart.findOrdersAbove(10000);
        System.out.println("Заказы дороже 10000:");
        expensive.forEach(o ->
                System.out.println(o.getName() + " - " + o.getPrice())
        );


        Map<Category, Long> countByCategory = cart.countByCategory();
        System.out.println("\nКоличество заказов по категориям:");
        countByCategory.forEach((category, count) ->
                System.out.println(category.getDisplayName() + " = " + count)
        );


        Map<Category, Double> sumByCategory = cart.sumPriceByCategory();
        System.out.println("\nСумма заказов по категориям:");
        sumByCategory.forEach((category, sum) ->
                System.out.println(category.getDisplayName() + " = " + sum)
        );
    }
}