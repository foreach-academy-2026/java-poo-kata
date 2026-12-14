package abstraction;

public abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    public String getDetails() {
        // area() est appelée dynamiquement : c'est la version de la sous-classe qui s'exécute
        return name + " (" + this.getClass().getSimpleName() + ") - Area: " + area();
    }
}
