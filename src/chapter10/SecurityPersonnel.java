package chapter10;

import java.util.Scanner;

public class SecurityPersonnel extends Employee {
    private String clearanceLevel;

    public SecurityPersonnel(String id, String name, String shift, String assignedZone, String clearanceLevel) {
        super(id, name, "Security Personnel", shift, assignedZone);
        setClearanceLevel(clearanceLevel);
    }

    public String getClearanceLevel() {
        return clearanceLevel;
    }

    public void setClearanceLevel(String clearanceLevel) {
        if (clearanceLevel == null || clearanceLevel.isBlank()) {
            throw new IllegalArgumentException("Clearance level cannot be blank.");
        }
        this.clearanceLevel = clearanceLevel.trim();
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setClearanceLevel(Main.readOptionalInput("Security Clearance Level", clearanceLevel));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Specialty: Containment & Security | Clearance: " + clearanceLevel);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Securing Perimeter");
        System.out.println("[Security] " + getName() + " (" + clearanceLevel + ") guards " + getAssignedZone() + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] Security officer " + getName() + " elevates alert posture in " + getAssignedZone() + ".");
    }
}