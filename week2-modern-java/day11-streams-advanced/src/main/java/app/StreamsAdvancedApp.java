package app;

public class StreamsAdvancedApp {
    public static void main(String[] args) {
        record Person(String name, String dept) {}
var people = java.util.List.of(new Person("Ana","Eng"), new Person("Bob","Eng"), new Person("Clara","HR"));
var grouped = people.stream().collect(java.util.stream.Collectors.groupingBy(Person::dept));
System.out.println(grouped);
    }
}
