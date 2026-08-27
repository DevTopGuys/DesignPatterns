package factorymethod.pizza;

public class Pizza {
    protected String name;

    public String getName() {
        return name;
    }

    //Rest of pizza implementation
    public void prepare() {
        System.out.println("Preparing precise amount of ingridients");
    }

    public void bake() {
        System.out.println("Baking for 30 minutes");
    }

    public void slice() {
        System.out.println("Slicing for 8 pieces");
    }

    public void pack() {
        System.out.println("Packing to pizzerias original box");
    }
}
