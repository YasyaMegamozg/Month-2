package lesson02;

public class Cat extends Animal {
    public Cat(String name, int speedOfRunning, int endurance, String breed) {
        // кот не умеет плавать, поэтому speedOfSwimming = 0
        super(name, speedOfRunning, 0, endurance, breed);
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать!");
        isTired = true;
    }
}
