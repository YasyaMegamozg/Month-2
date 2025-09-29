package lesson02;

public class Cat extends Animal {
    public Cat(String name, int speedOfRunning, int endurance) {
        // кот не умеет плавать, поэтому speedOfSwimming = 0
        super(name, speedOfRunning, 0, endurance);
    }

    @Override
    public double swim(int distance) {
        System.out.println(name + " не умеет плавать!");
        isTired = true;
        return -1;
    }
}
