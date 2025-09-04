package app;

public class LambdasApp {
    public static void main(String[] args) {
        java.util.function.Function<Integer,Integer> f = x -> x*x; System.out.println(f.apply(7));
    }
}
