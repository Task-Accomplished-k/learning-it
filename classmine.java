
public class HelloUtil {

    public static String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, Guest!";
        }
        return "Hello, " + name + "!";
    }

    public static void main(String[] args) {
        System.out.println(greet("Karthik"));
        System.out.println(greet(""));
    }
}