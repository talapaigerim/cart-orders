package kz.cart;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Cart {

    private List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }


    public List<Order> findOrdersAbove(double minPrice) {
        return orders.stream()
                .filter(o -> o.getPrice() > minPrice)
                .collect(Collectors.toList());
    }


    public Map<Category, Long> countByCategory() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCategory,
                        Collectors.counting()
                ));
    }


    public Map<Category, Double> sumPriceByCategory() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCategory,
                        Collectors.summingDouble(Order::getPrice)
                ));
    }
}