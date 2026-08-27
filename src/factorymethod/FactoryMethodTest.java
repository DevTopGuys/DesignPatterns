package factorymethod;

import factorymethod.pizzeria.AmericanPizzeria;
import factorymethod.pizzeria.ItalianPizzeria;
import factorymethod.pizzeria.Pizzeria;
import factorymethod.pizza.Pizza;

public class FactoryMethodTest {
    public static void main(String[] args) {
        Pizzeria americanStore = new AmericanPizzeria();
        Pizzeria italianStore = new ItalianPizzeria();

        System.out.println("=== American Pizzeria Ordering  ===");
        Pizza pizza1 = americanStore.orderPizza("AmericanCheese");
        System.out.println("Here's your order: " + pizza1.getName() + "\n");

        System.out.println("=== Italian Pizzeria Ordering ===");
        Pizza pizza2 = italianStore.orderPizza("ItalianPepperoni");
        System.out.println("Here's your order: " + pizza2.getName() + "\n");
    }
}