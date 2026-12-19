package chapter10;

import java.util.Scanner;

public abstract class Employee implements DutyWorker {
    private String id;
    private String name;
    private String role;
    private String shift;
    private String assignedZone;
    private String dutyStatus;

    public Employee(String id, String name, String role, String shift, String assignedZone) {
        setId(id);
        setName(name);
        setRole(role);
        setShift(shift);
        setAssignedZone(assignedZone);
        setDutyStatus("On Duty");
    }

    public String getId() {
        return id;
    }

    private void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be blank.");
        }
        this.id = id.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be blank.");
        }
        this.name = name.trim();
    }

    public String getRole() {
        return role;
    }

    private void setRole(String role) {
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Role cannot be blank.");
        }
        this.role = role.trim();
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        if (shift == null || shift.isBlank()) {
            throw new IllegalArgumentException("Shift cannot be blank.");
        }
        this.shift = shift.trim();
    }

    public String getAssignedZone() {
        return assignedZone;
    }

    public void setAssignedZone(String assignedZone) {
        if (assignedZone == null || assignedZone.isBlank()) {
            throw new IllegalArgumentException("Assigned zone cannot be blank.");
        }
        this.assignedZone = assignedZone.trim();
    }

    public String getDutyStatus() {
        return dutyStatus;
    }

    public void setDutyStatus(String dutyStatus) {
        if (dutyStatus == null || dutyStatus.isBlank()) {
            throw new IllegalArgumentException("Duty status cannot be blank.");
        }
        this.dutyStatus = dutyStatus.trim();
    }

    public abstract void editSubclassDetails(Scanner input);

    public void displayProfile() {
        System.out.printf("[%s] %s (%s) | Shift: %s | Zone: %s | Status: %s%n",
                id, name, role, shift, assignedZone, dutyStatus);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Working");
        System.out.println(name + " is carrying out duties in " + assignedZone + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println(name + " assists with special event: " + eventName + ".");
    }
}