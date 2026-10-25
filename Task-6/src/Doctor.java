public class Doctor extends MedicalStaff {

    public Doctor(String employeeID, String department,
                  int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performDuty() {
        System.out.println("Duty: Diagnosing and treating patients.");
    }
}
