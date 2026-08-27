package simplefactory.pizzeria;

import simplefactory.pizza.Pizza;
import simplefactory.menu.*;

public class SimplePizzaFactory {
    public Pizza createPizza(String pizzaName) {
        Pizza pizza = null;

        if (pizzaName.equals("Cheese")) {
            pizza = new Cheese();
        } else if (pizzaName.equals("Pepperoni")) {
            pizza = new Pepperoni();
        } else if (pizzaName.equals("Vegetarian")) {
            pizza = new Vegetarian();
        } else if (pizzaName.equals("Seafood")) {
            pizza = new Seafood();
        } else if (pizzaName.equals("Greece")) {
            pizza = new Greece();
        }

        return pizza;
    }
}

