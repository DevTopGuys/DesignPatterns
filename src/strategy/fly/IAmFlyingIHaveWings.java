package strategy.fly;

public class IAmFlyingIHaveWings implements FlyingInterface {
    @Override
    public void fly() {
        System.out.println("I am Flying");
    }
}

