package chapter10;

import java.util.Scanner;

public class Janitor extends Employee {
    private String sanitationFocus;

    public Janitor(String id, String name, String shift, String assignedZone, String sanitationFocus) {
        super(id, name, "Janitor", shift, assignedZone);
        setSanitationFocus(sanitationFocus);
    }

    public String getSanitationFocus() {
        return sanitationFocus;
    }

    public void setSanitationFocus(String sanitationFocus) {
        if (sanitationFocus == null || sanitationFocus.isBlank()) {
            throw new IllegalArgumentException("Sanitation focus cannot be blank.");
        }
        this.sanitationFocus = sanitationFocus.trim();
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setSanitationFocus(Main.readOptionalInput("Sanitation Focus", sanitationFocus));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Specialty: Sanitation & Cleanup | Focus: " + sanitationFocus);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Cleaning");
        System.out.println("[Janitor] " + getName() + " handles " + sanitationFocus + " in " + getAssignedZone() + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] Janitor " + getName() + " stages cleanup supplies in " + getAssignedZone() + ".");
    }
}