package app;

public class RecordsPatternsApp {
    public static void main(String[] args) {
        sealed interface Expr permits Num, Add {}
record Num(int n) implements Expr {}
record Add(Expr a, Expr b) implements Expr {}
Expr e = new Add(new Num(1), new Add(new Num(2), new Num(3)));
int val = switch (e) {
    case Num n -> n.n();
    case Add a -> switch (a) {
        case Add(var l, var r) -> ((Num)l).n() + ((Num)r).n();
        default -> 0;
    };
};
System.out.println(val);
    }
}
