package app;

public class TodoCli {
    public static void main(String[] args) {
        var todos = new java.util.ArrayList<String>();
java.util.Scanner sc = new java.util.Scanner(System.in);
System.out.println("Todo CLI: add <item> | list | quit");
while (true) {
    System.out.print("> ");
    String cmd = sc.next();
    if (cmd.equals("add")) { todos.add(sc.nextLine().trim()); }
    else if (cmd.equals("list")) { for (int i=0;i<todos.size();i++) System.out.println(i+": "+todos.get(i)); }
    else if (cmd.equals("quit")) { break; }
}
    }
}
