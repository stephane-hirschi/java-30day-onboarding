package app;

public class GuessingGame {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
int secret = 7; // TODO: randomize
System.out.print("Guess (1-10): ");
int g = sc.nextInt();
System.out.println(g == secret ? "Correct!" : "Nope, was " + secret);
    }
}
