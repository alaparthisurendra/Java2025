package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Order {
        private List<Item> items;

        public Order(List<Item> items) {
            this.items = items;
        }

        public List<Item> getItems() {
            return items;
        }

        public static void main(String[] args){
            Order o1 = new Order(List.of(
                    new Item("Electronics", "Phone", 1200),
                    new Item("Home", "Chair", 200)
            ));

            Order o2 = new Order(List.of(
                    new Item("Electronics", "Laptop", 3000),
                    new Item("Home", "Table", 500)
            ));

            List<Order> orderList = new ArrayList<>();
            orderList.add(o1);
            orderList.add(o2);

            orderList.stream().flatMap(e -> e.getItems().stream()).
                    collect(Collectors.toList()).forEach(System.out::println);


            Map<String, Double> map = orderList.stream().
                    flatMap(e -> e.getItems().stream()).collect(Collectors.groupingBy(Item::getCategory, Collectors.summingDouble(Item::getPrice)));

           System.out.println(map);
        }
    }


