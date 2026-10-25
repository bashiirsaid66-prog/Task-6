public abstract class MedicalStaff {
    String employeeID;
    String department;
    int workingHours;

    MedicalStaff(String employeeID, String department, int workingHours) {
        this.employeeID = employeeID;
        this.department = department;
        this.workingHours = workingHours;
    }
}
