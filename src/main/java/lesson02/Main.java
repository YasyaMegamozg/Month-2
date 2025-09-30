package lesson02;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("каспер", 5, 50, "кошка");
        Dog dog = new Dog("Бам", 6, 2, 60, "собака");
        Horse horse = new Horse("Хоби", 10, 4, 100, "лошадь");

        cat.run(20);
        cat.swim(10);
        cat.info();

        dog.run(30);
        dog.swim(10);
        dog.info();

        horse.run(50);
        horse.run(30);
        horse.swim(10);
        horse.info();
    }
}
