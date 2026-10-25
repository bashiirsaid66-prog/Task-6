public class Pharmacist extends MedicalStaff {

    public Pharmacist(String employeeID, String department,
                      int workingHours) {
        super(employeeID, department, workingHours);
    }

    @Override
    public void performDuty() {
        System.out.println("Duty: Preparing and dispensing medicines.");
    }
}
