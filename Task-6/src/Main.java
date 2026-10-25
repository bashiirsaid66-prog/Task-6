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
        System.out.println("MUKONO HOSPITAL STAFF");
        System.out.println("=====================");

        doctor.displayInfo();
        doctor.performDuty();

        System.out.println();

        nurse.displayInfo();
        nurse.performDuty();

        System.out.println();

        pharmacist.displayInfo();
        pharmacist.performDuty();

        System.out.println();

        technician.displayInfo();
        technician.performDuty();
    }
}