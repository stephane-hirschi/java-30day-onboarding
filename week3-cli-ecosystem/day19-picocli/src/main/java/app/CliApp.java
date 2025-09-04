package app;

public class CliApp {
    public static void main(String[] args) {
        new picocli.CommandLine(new Cli()).execute(args);

    }
}
