import java.util.Scanner;

public class MenuReader {
    private final Scanner scanner;

    public MenuReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readChoice(String prompt, String... validChoices) {
        while (true) {
            System.out.println(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }

            String choice = scanner.nextLine().trim();
            for (String validChoice : validChoices) {
                if (choice.equals(validChoice)) {
                    return choice;
                }
            }
            System.out.println("Invalid choice. Enter one of: " +
                    String.join(", ", validChoices) + ".");
        }
    }
}
