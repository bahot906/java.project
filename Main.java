public class Main {
    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant("Food House", "Main Street 10");

        Menu pizza = new Menu(1, "Pizza", 8.99);
        Menu burger = new Menu(2, "Burger", 5.49);


        Order order1 = new Order(101);
        order1.addItem(pizza);
        order1.addItem(burger);

        Order order2 = new Order(102);
        order2.addItem(pizza);


        System.out.println(restaurant);
        System.out.println(order1);
        System.out.println(order2);

 
        if (order1.calculateTotal() > order2.calculateTotal()) {
            System.out.println("Order 1 is more expensive than Order 2");
        } else {
            System.out.println("Order 2 is more expensive or equal to Order 1");
        }
    }
}

