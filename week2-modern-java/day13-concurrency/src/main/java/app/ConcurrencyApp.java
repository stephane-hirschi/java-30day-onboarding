package app;

public class ConcurrencyApp {
    public static void main(String[] args) {
        var pool = java.util.concurrent.Executors.newFixedThreadPool(4);
var futures = new java.util.ArrayList<java.util.concurrent.Future<Integer>>();
for(int i=0;i<8;i++){ int k=i; futures.add(pool.submit(()->k*k)); }
for(var f: futures) System.out.println(f.get());
pool.shutdown();
    }
}
