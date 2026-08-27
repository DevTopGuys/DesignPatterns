package strategy;

import strategy.ducks.Duck;
import strategy.fly.DoNotFly;
import strategy.fly.FlyingInterface;
import strategy.fly.IAmFlyingIHaveWings;
import strategy.quack.DoNotQuack;
import strategy.quack.Quack;
import strategy.quack.QuackingInterface;

public class StrategyTest extends Duck {
    QuackingInterface quackingInterface;
    FlyingInterface flyingInterface;

    public StrategyTest() {
        quackingInterface = new Quack();
        flyingInterface = new IAmFlyingIHaveWings();
    }
    public static void main(String[] args) {
          StrategyTest m = new StrategyTest();
          m.doFly();
          m.doQuack();
          m.swim();

          m.setQuack(new DoNotQuack());
          m.setFly(new DoNotFly());
          m.doFly();
          m.doQuack();
    }
}

