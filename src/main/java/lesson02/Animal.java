package lesson02;

public abstract class Animal {

    String name;
    int speedOfRunning;
    int speedOfSwimming;
    int endurance;
    boolean isTired = false;

    public Animal(String name, int speedOfRunning, int speedOfSwimming, int endurance) {
        this.name = name;
        this.speedOfRunning = speedOfRunning;
        this.speedOfSwimming = speedOfSwimming;
        this.endurance = endurance;
    }

    public double run(int distance) {
        int cost = distance;
        if (endurance >= cost) {
            endurance -= cost;
            double time = (double) distance / speedOfRunning;
            System.out.println(name + " пробежал " + distance + " м за " + time + " с. Осталось выносливости: " + endurance);
            return time;
        } else {
            isTired = true;
            System.out.println(name + " устал и не может пробежать " + distance + " м");
            return -1;
        }
    }
        public abstract double swim ( int distance);{
        }

        public void info () {
            System.out.println("Имя: " + name);
            System.out.println("Выносливость: " + endurance);
            System.out.println("Состояние: " + (isTired ? "устал" : "полон сил"));
        }
    }