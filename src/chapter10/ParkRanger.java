package chapter10;

import java.util.Scanner;

public class ParkRanger extends Employee {
    private String patrolSector;

    public ParkRanger(String id, String name, String shift, String assignedZone, String patrolSector) {
        super(id, name, "Park Ranger", shift, assignedZone);
        setPatrolSector(patrolSector);
    }

    public String getPatrolSector() {
        return patrolSector;
    }

    public void setPatrolSector(String patrolSector) {
        if (patrolSector == null || patrolSector.isBlank()) {
            throw new IllegalArgumentException("Patrol sector cannot be blank.");
        }
        this.patrolSector = patrolSector.trim();
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setPatrolSector(Main.readOptionalInput("Patrol Sector", patrolSector));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Specialty: Perimeter & Crowd Safety | Patrol Sector: " + patrolSector);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Patrolling");
        System.out.println("[Ranger] " + getName() + " patrols " + patrolSector + " in " + getAssignedZone() + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] Ranger " + getName() + " monitors guest safety barriers in " + getAssignedZone() + ".");
    }
}