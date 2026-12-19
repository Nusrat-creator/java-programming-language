package chapter10;

import java.util.Scanner;

public class OmnivoreDinosaur extends Dinosaur {
    private String dietMix;

    public OmnivoreDinosaur(String id, String name, String species, int age,
                            String enclosure, String healthStatus, String dietMix) {
        super(id, name, species, age, enclosure, healthStatus);
        setDietMix(dietMix);
    }

    public String getDietMix() {
        return dietMix;
    }

    public void setDietMix(String dietMix) {
        if (dietMix == null || dietMix.isBlank()) {
            throw new IllegalArgumentException("Diet mix cannot be blank.");
        }
        this.dietMix = dietMix.trim();
    }

    @Override
    public String getCategoryName() {
        return "Omnivore";
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setDietMix(Main.readOptionalInput("Omnivore Diet Mix", dietMix));
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("   Type: Omnivore | Diet Mix: " + dietMix);
    }

    @Override
    public void trackStatus() {
        setCurrentActivity("Foraging");
        System.out.println("[Tracker] " + getName() + " is foraging across " + getEnclosure() + ".");
    }

    @Override
    public void feed() {
        setCurrentActivity("Eating mixed rations");
        System.out.println("[Care] Serving balanced ration (" + dietMix + ") to " + getName() + " in " + getEnclosure() + ".");
    }

    @Override
    public void reactToSpecialEvent(String eventName) {
        System.out.println("[Event: " + eventName + "] " + getName() + " is monitored for curiosity and crowd reaction in " + getEnclosure() + ".");
    }
}