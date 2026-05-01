public abstract class Animal {

    private String speciesName;
    private double weight;
    private int age;
    private String gender;

    public Animal(String speciesName, double weight, int age, String gender) {
        this.speciesName = speciesName;
        this.weight = weight;
        this.age = age;
        this.gender = gender;
    }

    public String getSpeciesName() {
        return speciesName;
    }

    public double getWeight() {
        return weight;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public abstract double getDosage();

    public abstract String getFeedSchedule();
}