interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() { System.out.println("Drawing a circle"); }
}

class Invoice { }

public class CastToInterface {
    static void tryToDraw(Object o) {
        try {
            Drawable d = (Drawable) o;
            d.draw();
        } catch (ClassCastException e) {
            System.out.println("no Drawable: " + o.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        tryToDraw(new Circle());
        tryToDraw(new Invoice());
    }
}
