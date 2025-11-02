import java.util.Scanner;

public class lab_Activity_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("Enter a binary string (or type 'exit' to quit): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit")) {
                System.out.println("Exiting program...");
                running = false;
                break;
            }

            if (!input.matches("[01]+")) {
                System.out.println("Invalid input. Please enter a binary string (only 0s and 1s).");
                continue;
            }

            String currentState = "q0";

            for (char symbol : input.toCharArray()) {
                switch (currentState) {
                    case "q0":
                        currentState = (symbol == '0') ? "q1" : "q0";
                        break;
                    case "q1":
                        currentState = (symbol == '0') ? "q1" : "q2";
                        break;
                    case "q2":
                        currentState = (symbol == '0') ? "q1" : "q0";
                        break;
                }
            }

            if (currentState.equals("q2"))
                System.out.println("Accepted");
            else
                System.out.println("Rejected");
        }

        scanner.close();
        System.exit(0);
    }
}