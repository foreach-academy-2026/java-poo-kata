package polymorphism;

public class Cat extends Animal {
    private final int lives;

    public Cat(String name, int lives) {
        super(name);
        this.lives = lives;
    }

    public int getLives() {
        return lives;
    }

    @Override
    public String speak() {
        return "Meow";
    }
}
