public class Feline extends Animal {

    public Feline(String speciesName, double weight, int age, String gender) {
        super(speciesName, weight, age, gender);
    }

    @Override
    public double getDosage() {
        return getWeight() * 0.05;
    }

    @Override
    public String getFeedSchedule() {
        return "Günde 2 kez et ile beslenmelidir.";
    }
}