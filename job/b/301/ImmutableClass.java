public final class ImmutableClass {
    private final int value;

    public ImmutableClass(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static void main(String[] args) {
        ImmutableClass ic = new ImmutableClass(10);
        System.out.println("Value: " + ic.getValue());
    }
}
