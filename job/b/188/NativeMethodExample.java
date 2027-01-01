public class NativeMethodExample {
    // Declaration of a native method
    public native void displayMessage();

    static {
        // Load the library containing the native method implementation
        System.loadLibrary("NativeLib");
    }

    public static void main(String[] args) {
        new NativeMethodExample().displayMessage();
    }
}
