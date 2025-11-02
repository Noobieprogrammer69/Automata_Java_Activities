import java.util.*;

public class lab_Activity_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a string (or 'exit' to quit): ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Program stopped.");
                break;
            }

            Set<Integer> current = new HashSet<>();
            current.add(0);

            for (char c : input.toCharArray()) {
                Set<Integer> next = new HashSet<>();
                for (int state : current) {
                    if (state == 0) {
                        if (c == 'a') next.addAll(Arrays.asList(0, 1));
                        if (c == 'b') next.add(0);
                    } else if (state == 1) {
                        if (c == 'b') next.add(2);
                    } else if (state == 2) {
                        next.add(2);
                    }
                }
                current = next;
            }

            if (current.contains(2))
                System.out.println("Accepted");
            else
                System.out.println("Rejected");
        }
    }
}
