public abstract class MedicalStaff {
    String employeeID;
    String department;
    int workingHours;

    MedicalStaff(String employeeID, String department, int workingHours) {
        this.employeeID = employeeID;
        this.department = department;
        this.workingHours = workingHours;
    }
    public void displayInfo() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    public abstract void performDuty();
}
