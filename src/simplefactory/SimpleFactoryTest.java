package simplefactory;

import simplefactory.pizza.Pizza;
import simplefactory.pizzeria.SimplePizzaFactory;
import simplefactory.pizzeria.SimplePizzeria;

public class SimpleFactoryTest {
    public static void main(String[] args) {
        SimplePizzaFactory factory = new SimplePizzaFactory();
        SimplePizzeria pizzeria = new SimplePizzeria(factory);

        Pizza pizza = pizzeria.orderPizza("Cheese");
        System.out.println("Here's your order: " + pizza.getName() + "\n");
    }
}
