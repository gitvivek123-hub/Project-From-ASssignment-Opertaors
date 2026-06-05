class CallValue{
    public static void main(String[] args) {
        int a = 5;
        System.out.println("Before calling the method: " + a);
        modifyValue(a);
        System.out.println("After calling the method: " + a);
    }

    public static void modifyValue(int value) {
        value = 10; // This will not affect the original variable 'a' in the main method
    }
}