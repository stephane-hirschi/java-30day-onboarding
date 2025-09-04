package app;

public class GenericsApp {
    public static void main(String[] args) {
        Box<Integer> b = new Box<>(123); System.out.println(b.get());
    }
}
