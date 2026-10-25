public class LaboratoryTechnician extends MedicalStaff {

    public LaboratoryTechnician(String employeeID, String department,
                                int workingHours) {
        super(employeeID, department, workingHours);
    }
    @Override
    public void performDuty() {
        System.out.println("Duty: Conducting laboratory tests on samples.");
    }
}
