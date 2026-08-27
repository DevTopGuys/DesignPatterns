package simplefactory.pizzeria;

import simplefactory.pizza.Pizza;

public class SimplePizzeria {
    SimplePizzaFactory factory;

    public SimplePizzeria(SimplePizzaFactory factory) {
        this.factory = factory;
    }

    public Pizza orderPizza(String pizzaName){
        Pizza pizza;

        pizza = factory.createPizza(pizzaName);

        pizza.prepare();
        pizza.bake();
        pizza.slice();
        pizza.pack();

        return pizza;
    }
}
