public class Nurse extends MedicalStaff {

    public Nurse(String employeeID, String department,
                 int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performDuty() {
        System.out.println("Duty: Caring for patients and monitoring health.");
    }
}
