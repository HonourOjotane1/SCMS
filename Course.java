public class Course {

    private String courseCode;
    private String courseTitle;
    private int unit;

    public Course(String courseCode, String courseTitle, int unit) {
        this.courseCode = courseCode.trim().toUpperCase(); // trims any whitespace and sets the course code to uppercase for consistency.
        this.courseTitle = courseTitle.trim(); 
        this.unit = unit;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getUnit() {
        return unit;
    }

    /**
     * Convert course into a single line suitable for saving to a .txt file.
     * Format: CODE|TITLE|UNIT
     */
    public String toFileLine() {
        return courseCode + "|" + courseTitle + "|" + unit;
    }

    /**
     * Rebuild a Course object from a saved file line.
     * Throw InvalidCourseDataException if the line is invalid.
     */
    public static Course fromFileLine(String line) throws InvalidCourseDataException {
        String[] parts = line.split("\\|");
        if (parts.length != 3) {
            throw new InvalidCourseDataException("Invalid record in file: " + line);
        }
        try {
            String code = parts[0].trim();
            String title = parts[1].trim();
            int unit = Integer.parseInt(parts[2].trim());
            return new Course(code, title, unit);
        } catch (NumberFormatException e) {
            throw new InvalidCourseDataException("Invalid unit value in file line: " + line);
        }
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d unit(s))", courseCode, courseTitle, unit);
    }
}