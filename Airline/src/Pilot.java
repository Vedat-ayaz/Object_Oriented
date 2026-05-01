public class Pilot {

    private String pilotId;
    private String name;
    private int experienceLevel;

    public Pilot(String pilotId, String name, int experienceLevel) {
        this.pilotId = pilotId;
        this.name = name;
        this.experienceLevel = experienceLevel;
    }

    public String getPilotId() {
        return pilotId;
    }

    public String getName() {
        return name;
    }

    public int getExperienceLevel() {
        return experienceLevel;
    }
}