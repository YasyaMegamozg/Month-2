package lesson001;

public class MainApplication {
    public static void main(String[] args) {
        Box box = new Box(10, 30, 50, "pink");
        box.informationOfBox();
        box.changeColor("red");
        box.informationOfBox();
        box.putItem("Книга");
        box.openBox();
        box.putItem("Книга");
        box.putItem("роза");
        box.takeItem();

        box.closeBox();
    }
}