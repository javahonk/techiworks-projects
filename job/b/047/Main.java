abstract class Marker {
    // No methods, used to mark subclasses for special processing.
}

class SpecialClass extends Marker {
    void specialMethod() {
        System.out.println("Special method executed.");
    }
}

public class Main {
    public static void main(String[] args) {
        SpecialClass special = new SpecialClass();
        special.specialMethod(); // Output: Special method executed.
    }
}
