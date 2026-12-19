public abstract class Lecturer {

    private String lecturerId;
    private String name;

    public Lecturer(String lecturerId, String name) {
        if (lecturerId == null || lecturerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Lecturer ID is required.");
        }
        this.lecturerId = lecturerId.trim();
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Lecturer name is required.");
        }
        this.name = name.trim();
    }

    public String getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(String lecturerId) {
        if (lecturerId == null || lecturerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Lecturer ID is required.");
        }
        this.lecturerId = lecturerId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Lecturer name is required.");
        }
        this.name = name.trim();
    }

    public abstract double calculateSalary();

    public abstract void displayInformation();
}
