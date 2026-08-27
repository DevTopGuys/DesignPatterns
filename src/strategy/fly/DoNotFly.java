package strategy.fly;

public class DoNotFly implements FlyingInterface{
    @Override
    public void fly() {
        System.out.println("I can't fly :(");
    }
}

