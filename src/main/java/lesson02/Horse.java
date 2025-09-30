package lesson02;

public class Horse extends Animal {
    public Horse(String name, int speedOfRunning, int speedOfSwimming, int endurance, String breed) {
        super(name, speedOfRunning, speedOfSwimming, endurance, breed);
    }

    @Override
    public void swim(int distance) {
        int cost = distance * 4; // лошадь тратит 4 ед на 1 м
        if (endurance >= cost) {
            endurance -= cost;
            double time = (double) distance / speedOfSwimming;
            System.out.println(name + " проплыл " + distance + " м за " + time + " с. Осталось выносливости: " + endurance);

        } else {
            isTired = true;
            System.out.println(name + " устал и не может проплыть " + distance + " м");

        }

    }

}