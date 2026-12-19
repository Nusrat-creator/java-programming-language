package chapter10;

import java.util.Scanner;

public class TourGuide extends Employee {
    private String tourRoute;

    public TourGuide(String id, String name, String shift, String assignedZone, String tourRoute) {
        super(id, name, "Tour Guide", shift, assignedZone);
        setTourRoute(tourRoute);
    }

    public String getTourRoute() {
        return tourRoute;
    }

    public void setTourRoute(String tourRoute) {
        if (tourRoute == null || tourRoute.isBlank()) {
            throw new IllegalArgumentException("Tour route cannot be blank.");
        }
        this.tourRoute = tourRoute.trim();
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setTourRoute(Main.readOptionalInput("Tour Route", tourRoute));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Specialty: Guest Tours | Route: " + tourRoute);
    }

    @Override
    public void performDuty() {
        setDutyStatus("Leading Tour");
        System.out.println("[Guide] " + getName() + " leads guests along " + tourRoute + " in " + getAssignedZone() + ".");
    }

    @Override
    public void handleSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] Guide " + getName() + " briefs guests on " + eventName + " along " + tourRoute + ".");
    }
}