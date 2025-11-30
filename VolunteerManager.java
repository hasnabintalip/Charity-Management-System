package volunteerproject;

import java.util.ArrayList;

public class VolunteerManager {

    private ArrayList<Volunteer> volunteers = new ArrayList<>();

    public void addVolunteer(String name, String phone) {
        volunteers.add(new Volunteer(name, phone));
    }

    public Volunteer searchVolunteer(String name) {
        for (Volunteer v : volunteers) {
            if (v.getName().equalsIgnoreCase(name)) {
                return v;
            }
        }
        return null;
    }

    public boolean editVolunteer(String name, String choice, String newValue) {
        Volunteer v = searchVolunteer(name);

        if (v == null) return false;

        if (choice.equalsIgnoreCase("N")) {
            v.setName(newValue);
        } else if (choice.equalsIgnoreCase("P")) {
            v.setPhone(newValue);
        } else {
            return false;
        }
        return true;
    }

    public boolean deleteVolunteer(String name) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getName().equalsIgnoreCase(name)) {
                volunteers.remove(i);
                return true;
            }
        }
        return false;
    }

    public void listVolunteers() {
        if (volunteers.isEmpty()) {
            System.out.println("لا يوجد متطوعين مسجلين.");
            return;
        }

        for (int i = 0; i < volunteers.size(); i++) {
            System.out.println((i+1) + "- " + volunteers.get(i));
        }
    }
}