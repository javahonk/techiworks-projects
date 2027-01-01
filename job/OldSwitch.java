public class OldSwitch {

    enum Size { SMALL, LARGE }

    static int shipping(Size size) {
        int cents = 0;
        switch (size) {
            case SMALL:
                cents = 390;
            case LARGE:
                cents = 690;
        }
        return cents;
    }

    public static void main(String[] args) {
        System.out.println("small: " + shipping(Size.SMALL));
        System.out.println("large: " + shipping(Size.LARGE));
    }
}
