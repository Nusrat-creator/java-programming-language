package chapter10;

import java.util.Scanner;

public class Veterinarian extends Employee {
    private String medicalSpecialty;

    public Veterinarian(String id, String name, String shift, String assignedZone, String medicalSpecialty) {
        super(id, name, "Veterinarian", shift, assignedZone);
        setMedicalSpecialty(medicalSpecialty);
    }

    public String getMedicalSpecialty() {
        return medicalSpecialty;
    }

    public void setMedicalSpecialty(String medicalSpecialty) {
        if (medicalSpecialty == null || medicalSpecialty.isBlank()) {
            throw new IllegalArgumentException("Medical specialty cannot be blank.");
        }
        this.medicalSpecialty = medicalSpecialty.trim();
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setMedicalSpecialty(Main.readOptionalInput("Medical Specialty", medicalSpecialty));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Specialty: Veterinary Care | Focus: " + medicalSpecialty);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Conducting Checkups");
        System.out.println("[Vet] Dr. " + getName() + " performs " + medicalSpecialty + " checks in " + getAssignedZone() + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] Vet " + getName() + " stands by for dinosaur stress/health monitoring in " + getAssignedZone() + ".");
    }
}