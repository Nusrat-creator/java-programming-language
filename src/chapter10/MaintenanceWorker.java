package chapter10;

import java.util.Scanner;

public class MaintenanceWorker extends Employee {
    private String maintenanceSystem;

    public MaintenanceWorker(String id, String name, String shift, String assignedZone, String maintenanceSystem) {
        super(id, name, "Maintenance Worker", shift, assignedZone);
        setMaintenanceSystem(maintenanceSystem);
    }

    public String getMaintenanceSystem() {
        return maintenanceSystem;
    }

    public void setMaintenanceSystem(String maintenanceSystem) {
        if (maintenanceSystem == null || maintenanceSystem.isBlank()) {
            throw new IllegalArgumentException("Maintenance system cannot be blank.");
        }
        this.maintenanceSystem = maintenanceSystem.trim();
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setMaintenanceSystem(Main.readOptionalInput("Maintenance System", maintenanceSystem));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Specialty: Infrastructure & Repairs | System: " + maintenanceSystem);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Inspecting Systems");
        System.out.println("[Maintenance] " + getName() + " services " + maintenanceSystem + " in " + getAssignedZone() + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] Maintenance worker " + getName() + " verifies " + maintenanceSystem + " in " + getAssignedZone() + ".");
    }
}