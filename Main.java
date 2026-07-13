import java.io.IOException;
import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CourseManager manager = new CourseManager();
    private static final String DEFAULT_FILE = "courses.txt";

    public static void main(String[] args) {
        System.out.println(" STUDENT COURSE MANAGEMENT SYSTEM");
        runMenu();
        System.out.println("Bye!");
        scanner.close();
    }

    // Recursive menu - runs until user selects option 7 (Exit).
    private static void runMenu() {
        printMenu();
        int choice = readInt("Please enter your choice (1-7): ");

        /*The switch statement is equivalent to the if-elif-else statement, and is more readable. 
        It reads the choice variable and executes the corresponding case block. 
        If the choice does not match any case, it executes the default block.*/
        if (choice == 1) {
            handleAddCourse();
        } else if (choice == 2) {
            manager.viewAllCourses();
        } else if (choice == 3) {
            handleSearchCourse();
        } else if (choice == 4) {
            handleComputeTotalUnits();
        } else if (choice == 5) {
            handleSaveToFile();
        } else if (choice == 6) {
            handleLoadFromFile();
        } else if (choice == 7) {
            return; // this stops recursion, exits program
        } else {
            System.out.println("Invalid option. Please choose a number between 1 and 7.");
        }
        
        System.out.println(); // spacing between operations
        runMenu(); // recursive call: shows the menu again
    }

    private static void printMenu() {
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course by Code");
        System.out.println("4. Compute Total Units");
        System.out.println("5. Save to File");
        System.out.println("6. Load from File");
        System.out.println("7. Exit Program");
    }

    private static void handleAddCourse() {
        try {
            System.out.print("Enter course code (e.g. COS201): ");
            String code = scanner.nextLine();

            System.out.print("Enter course title (e.g. Programming I): ");
            String title = scanner.nextLine();

            int unit = readInt("Enter course unit (1-6): ");

            manager.addCourse(code, title, unit);
            System.out.println("Your course has been added successfully.");
        } catch (InvalidCourseDataException e) {
            System.out.println("Could not add course: " + e.getMessage());
        }
    }

    private static void handleSearchCourse() {
        System.out.print("Enter course code to search for courses: ");
        String code = scanner.nextLine();
        Course found = manager.searchByCode(code);
        if (found != null) {
            System.out.println("Course found:");
            System.out.println(found);
        } else {
            System.out.println("No course found with code '" + code.trim().toUpperCase() + "'."); // trim().toUpperCase() to ensure the user input follows standard.
        }
    }

    private static void handleComputeTotalUnits() {
        int total = manager.computeTotalUnits();
        System.out.println("Total courses recorded: " + manager.getCourseCount());
        System.out.println("Total units: " + total);
    }

    private static void handleSaveToFile() {
        System.out.print("Enter filename to save to (leave blank to save to '" + DEFAULT_FILE + "'): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) filename = DEFAULT_FILE;
        try {
            manager.saveToFile(filename);
            System.out.println("Your courses have been saved successfully to '" + filename + "'.");
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    private static void handleLoadFromFile() {
        System.out.print("Enter filename to load from (leave blank to load from '" + DEFAULT_FILE + "'): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) filename = DEFAULT_FILE;
        try {
            int skipped = manager.loadFromFile(filename);
            System.out.println("Your courses have been loaded successfully from '" + filename + "'.");
            if (skipped > 0) {
                System.out.println(skipped + " malformed line(s) were skipped.");
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // checks that input is a valid integer, if not, it prompts the user again until a valid integer is entered.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}