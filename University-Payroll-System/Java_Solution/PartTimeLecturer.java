public class PartTimeLecturer extends Lecturer {

    private double teachingHours;
    private double hourlyRate;

    public PartTimeLecturer(
            String id,
            String name,
            double teachingHours,
            double hourlyRate) {

        super(id, name);
        this.teachingHours = requireNonNegative(teachingHours, "Teaching hours");
        this.hourlyRate = requireNonNegative(hourlyRate, "Hourly rate");
    }

    public double getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(double teachingHours) {
        this.teachingHours = requireNonNegative(teachingHours, "Teaching hours");
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = requireNonNegative(hourlyRate, "Hourly rate");
    }

    private double requireNonNegative(double value, String field) {
        if (value < 0 || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(field + " must be a valid non-negative number.");
        }
        return value;
    }

    @Override
    public double calculateSalary() {
        return teachingHours * hourlyRate;
    }

    @Override
    public void displayInformation() {
        System.out.println("Employment Type: Part-time");
        System.out.println("Lecturer ID: " + getLecturerId());
        System.out.println("Name: " + getName());
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.printf("Hourly Rate: $%,.2f%n", hourlyRate);
        System.out.printf("Total Salary: $%,.2f%n", calculateSalary());
    }
}
