package app;
@picocli.CommandLine.Command(name="cli", mixinStandardHelpOptions = true)
public class Cli implements Runnable {
    @picocli.CommandLine.Option(names="--name", defaultValue="world") String name;
    public void run(){ System.out.println("Hello, " + name); }
}
