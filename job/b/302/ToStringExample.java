public class ToStringExample {
    private int value;

    public ToStringExample(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "ToStringExample{" + "value=" + value + '}';
    }

    public static void main(String[] args) {
        ToStringExample example = new ToStringExample(100);
        System.out.println(example);
    }
}
