

public class HelloApp {

    public static void main(String[] args) {

        // Check if argument is passed, else use default "World"
        String name;

        if (args.length > 0) {
            name = args[0];
        } else {
            name = "World";
        }

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}