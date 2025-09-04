package app;

public class WordFreq {
    public static void main(String[] args) {
        var text = java.util.List.of("java","stream","java","collections","java");
var map = new java.util.HashMap<String, Integer>();
for (var w : text) map.merge(w, 1, Integer::sum);
System.out.println(map);
    }
}
