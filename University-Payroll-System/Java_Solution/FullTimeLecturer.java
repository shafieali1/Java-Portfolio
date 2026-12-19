public class FullTimeLecturer extends Lecturer {

    private double basicSalary;
    private double researchAllowance;
    private double administrativeAllowance;

    public FullTimeLecturer(
            String id,
            String name,
            double basicSalary,
            double researchAllowance,
            double administrativeAllowance) {

        super(id, name);
        this.basicSalary = requireNonNegative(basicSalary, "Basic salary");
        this.researchAllowance = requireNonNegative(researchAllowance, "Research allowance");
        this.administrativeAllowance = requireNonNegative(administrativeAllowance, "Administrative allowance");
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = requireNonNegative(basicSalary, "Basic salary");
    }

    public double getResearchAllowance() {
        return researchAllowance;
    }

    public void setResearchAllowance(double researchAllowance) {
        this.researchAllowance = requireNonNegative(researchAllowance, "Research allowance");
    }

    public double getAdministrativeAllowance() {
        return administrativeAllowance;
    }

    public void setAdministrativeAllowance(double administrativeAllowance) {
        this.administrativeAllowance = requireNonNegative(administrativeAllowance, "Administrative allowance");
    }

    private double requireNonNegative(double value, String field) {
        if (value < 0 || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(field + " must be a valid non-negative number.");
        }
        return value;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + researchAllowance + administrativeAllowance;
    }

    @Override
    public void displayInformation() {
        System.out.println("Employment Type: Full-time");
        System.out.println("Lecturer ID: " + getLecturerId());
        System.out.println("Name: " + getName());
        System.out.printf("Basic Salary: $%,.2f%n", basicSalary);
        System.out.printf("Research Allowance: $%,.2f%n", researchAllowance);
        System.out.printf("Administrative Allowance: $%,.2f%n", administrativeAllowance);
        System.out.printf("Total Salary: $%,.2f%n", calculateSalary());
    }
}
