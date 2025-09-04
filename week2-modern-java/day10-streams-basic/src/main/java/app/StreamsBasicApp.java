package app;

public class StreamsBasicApp {
    public static void main(String[] args) {
        var sum = java.util.stream.IntStream.rangeClosed(1,10).filter(n->n%2==0).sum(); System.out.println(sum);
    }
}
