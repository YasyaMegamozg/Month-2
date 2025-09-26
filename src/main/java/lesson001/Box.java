package lesson001;

public class Box {
    private final int height;
    private final int width;
    private final int depth;
    private String color;
    private String item;
    private boolean isOpen;

    //getters
    public int getDepth() {
        return depth;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    //конструктор
    public Box(int height, int width, int depth, String color) {
        this.depth = depth;
        this.height = height;
        this.width = width;
        this.color = color;
        item = null;
    }

    //методы
    public void openBox() {
        isOpen = true;
        System.out.println("Коробка открыта");
    }

    public void closeBox() {
        isOpen = false;
        System.out.println("Коробка закрыта");
    }

    public void changeColor(String newColor) {
        color = newColor;
        System.out.println("Коробку перекрасили в цвет: " + newColor);
    }

    public void putItem(String newItem){
        if (!isOpen){
            System.out.println("НЕЛЬЗЯ ПОЛОЖИТЬ. КОРОБКА ЗАКРЫТА");
            return;
        }
        if (item !=null){
            System.out.println("В коробке уже есть что то: " + item);
        } else {
            item = newItem;
            System.out.println("В коробке теперь лежит: " + newItem);
        }
    }
    public void takeItem(){
            if (!isOpen) {
                System.out.println("Нельзя достать: коробка закрыта");
                return;
            }
            if (item == null) {
                System.out.println("Коробка пустая");
            } else {
                System.out.println("Достали из коробки: " + item);
                item = null;
            }

    }

    public void informationOfBox() {
        System.out.println("Размеры коробки:" + depth + "x" + height + "x" + width);
        System.out.println("Цвет Коробки: " + color);
    }

}
