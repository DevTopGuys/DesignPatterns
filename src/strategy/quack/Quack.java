package strategy.quack;

public class Quack implements QuackingInterface {
    @Override
    public void quack() {
        System.out.println("Quack Quack");
    }
}
