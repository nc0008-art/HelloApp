public class HelloApp {
    public static void main(String[] args) {

        String message;

        // Check if arguments are provided
        if (args.length > 0) {
            // Join all names with comma and space
            String joinedNames = String.join(", ", args);
            message = "Hello, " + joinedNames + "!";
        } else {
            // Default case
            message = "Hello, World!";
        }

        // Print the greeting
        System.out.println(message);
    }
}