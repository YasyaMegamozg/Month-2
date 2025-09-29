package lesson02;

public class Dog extends Animal {
    public Dog(String name, int speedOfRunning, int speedOfSwimming, int endurance) {
        super(name, speedOfRunning, speedOfSwimming, endurance);
    }

    @Override
    public double swim(int distance) {
        int cost = distance * 2; // собака тратит 2 ед на 1 м
        if (endurance >= cost) {
            endurance -= cost;
            double time = (double) distance / speedOfSwimming;
            System.out.println(name + " проплыл " + distance + " м за " + time + " с. Осталось выносливости: " + endurance);
            return time;
        } else {
            isTired = true;
            System.out.println(name + " устал и не может проплыть " + distance + " м");
            return -1;
        }
    }
}
