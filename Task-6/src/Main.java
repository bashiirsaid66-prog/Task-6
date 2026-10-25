public class Main {
    public static void main(String[] args) {

        MedicalStaff doctor =
                new Doctor("D101", "Emergency", 8);

        MedicalStaff nurse =
                new Nurse("N102", "Maternity", 8);

        MedicalStaff pharmacist =
                new Pharmacist("P103", "Pharmacy", 7);

        MedicalStaff technician =
                new LaboratoryTechnician("L104", "Laboratory", 8);
    }
}