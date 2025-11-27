/**
 * Represents a Student.
 * This class demonstrates INHERITANCE.
 * It 'extends' the abstract User class and provides concrete
 * implementations for the abstract methods.
 */
public class Student extends User {

    /**
     * Constructor for Student.
     * It calls the 'super' constructor (the User constructor).
     * @param userId The student's ID.
     * @param name The student's name.
     */
    public Student(String userId, String name) {
        super(userId, name);
    }

    /**
     * This is the CONCRETE IMPLEMENTATION of the abstract method from User.
     * This is part of POLYMORPHISM.
     * @return The role "Student".
     */
    @Override
    public String getRole() {
        return "Student";
    }

    /**
     * Concrete implementation for a Student's loan period.
     * @return 14 days.
     */
    @Override
    public int getMaxLoanPeriod() {
        return 14; // Students can borrow for 14 days
    }
}