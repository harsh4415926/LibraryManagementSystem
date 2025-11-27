/**
 * Represents a Faculty member.
 * This class also demonstrates INHERITANCE.
 * It provides different implementations for the abstract methods
 * than the Student class.
 */
public class Faculty extends User {

    /**
     * Constructor for Faculty.
     * It calls the 'super' constructor (the User constructor).
     * @param facultyId The faculty's ID.
     * @param name The faculty's name.
     */
    public Faculty(String facultyId, String name) {
        super(facultyId, name);
    }

    /**
     * This is the CONCRETE IMPLEMENTATION for Faculty.
     * This is part of POLYMORPHISM.
     * @return The role "Faculty".
     */
    @Override
    public String getRole() {
        return "Faculty";
    }

    /**
     * Concrete implementation for a Faculty's loan period.
     * This is different from a Student's.
     * @return 30 days.
     */
    @Override
    public int getMaxLoanPeriod() {
        return 30; // Faculty can borrow for 30 days
    }
}
