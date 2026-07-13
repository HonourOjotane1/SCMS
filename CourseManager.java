import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CourseManager {

    private List<Course> courses;

    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    /**
     * Add a new course after validating the input data.
     * Reject duplicate course codes and ensure unit values do not exceed 6.
     */
    public void addCourse(String code, String title, int unit) throws InvalidCourseDataException {
        if (code == null || code.trim().isEmpty()) {
            throw new InvalidCourseDataException("The Course code cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidCourseDataException("The Course title cannot be empty.");
        }
        if (unit <= 0 || unit > 6) {
            throw new InvalidCourseDataException("The Course unit must be between 1 and 6.");
        }
        if (searchByCode(code) != null) {
            throw new InvalidCourseDataException("A course with code '" + code.trim().toUpperCase()
                    + "' already exists.");
        }
        courses.add(new Course(code, title, unit));
    }

    /** View all stored courses using a simple loop (iteration). */
    public void viewAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses have been added yet.");
            return;
        }
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-10s %-30s %s%n", "CODE", "TITLE", "UNIT");
        System.out.println("-------------------------------------------------------------");
        for (Course c : courses) {
            System.out.println(c);
        }
        System.out.println("-------------------------------------------------------------");
    }

    /**
     * search for a course by its code.
     * Use a recursive helper method that goes through the list
     * one by one until it finds  a match or gets to the end of the list. 
     */
    public Course searchByCode(String code) {
        if (code == null) return null;
        return recursiveSearch(code.trim().toUpperCase(), 0);
    }

    /**
     * Recursive search through the course list.
     *index reaches the end of the list and returns not found (null).
     * Recursive case: check current index, else recurse on index + 1.
     */
    private Course recursiveSearch(String code, int index) {
        // item not found. 
        if (index >= courses.size()) {
            return null;
        }
        Course current = courses.get(index);
        if (current.getCourseCode().equals(code)) {
            return current; // found a match
        }
        return recursiveSearch(code, index + 1); // recursive case; check next index
    }

    /** Compute the total number of units using an iterative loop. */
    public int computeTotalUnits() {
        int total = 0;
        for (Course c : courses) {
            total += c.getUnit();
        }
        return total;
    }

    public int getCourseCount() {
        return courses.size();
    }

    /** Save all courses to a .txt file, one course per line. */
    public void saveToFile(String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Course c : courses) {
                writer.write(c.toFileLine());
                writer.newLine();
            }
        }
    }

    /**
     * Loads courses from .txt file, replacing any current in-memory list.
     * * handle error due to invalid lines.
     */
    public int loadFromFile(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + filename + "' does not exist.");
        }
        List<Course> loaded = new ArrayList<>();
        int skipped = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    loaded.add(Course.fromFileLine(line));
                } catch (InvalidCourseDataException e) {
                    System.out.println("Skipping bad line while loading: " + e.getMessage());
                    skipped++;
                }
            }
        }
        this.courses = loaded;
        return skipped;
    }
}